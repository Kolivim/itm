package myitm;

import myitm.kim.recode.IntermediateValues;
import myitm.kim.recode.enums.ErrorEnum;
import myitm.kim.recode.complex.Complex;
import myitm.kim.recode.enums.ModEnum;
import myitm.kim.recode.enums.ModeEnum;
import myitm.kim.recode.enums.WarningEnum;

/**
 * Исходный класс itm_p2p.cpp из https://github.com/Sciumo/itm/blob/master/src/itm_p2p.cpp
 */
public class ItmP2P {

    private double  A__db;  /** Basic transmission loss, in dB */

    private WarningEnum warningEnum;

    private ValidateInputs validateInputs = new ValidateInputs();

    private InitializePointToPoint initializePointToPoint = new InitializePointToPoint();

    private QuickPfl quickPfl = new QuickPfl();

    private LongleyRice longleyRice = new LongleyRice();

    private FreeSpaceLoss freeSpaceLoss = new FreeSpaceLoss();

    private Variability variability = new Variability();


    public ItmP2P() {}


    /*=============================================================================
         |
         |  Description: The ITS Irregular Terrain Model (ITM).  This function
         |               exposes point-to-point mode functionality, with variability
         |               specified with time/location/situation (TLS).
         |
         |        Input:  h_tx__meter       - Structural height of the TX, in meters
         |                h_rx__meter       - Structural height of the RX, in meters
         |                pfl[2]            - Terrain data, in PFL format
         |                climate           - Radio climate enum
         |                N_0               - Refractivity, in N-Units
         |                f__mhz            - Frequency, in MHz
         |                pol               - Polarization enum
         |                epsilon           - Relative permittivity
         |                sigma             - Conductivity
         |                mdvar             - Mode of variability
         |                time              - Time percentage, 0 < time < 100
         |                location          - Location percentage, 0 < location < 100
         |                situation         - Situation percentage, 0 < situation < 100
         |
         |      Outputs:  A__db             - Basic transmission loss, in dB
         |                warnings          - Warning flags
         |                interValues       - Struct of intermediate values
         |
         |      Returns:  error             - Error code
         |
         *===========================================================================*/
    public int ITM_P2P_TLS_Ex(double h_tx__meter, double h_rx__meter, double[] pfl, int climate, double N_0, double f__mhz,
                              int pol, double epsilon, double sigma, int mdvar, double time, double location, double situation,
                              double A__db /* *A__db */ , WarningEnum warnings /* long *warnings */ , IntermediateValues interValues /* *interValues */ ) {

        double N_s;                 // Surface refractivity, in N-Units
        double gamma_e;             // Curvature of the effective earth
        double delta_h__meter;      // Terrain irregularity parameter
        double d__meter;            // Path distance, in meters
        Complex Z_g;	    // Ground impedance                                                                         /* complex<double> Z_g; */
        double[] theta_hzn /*[2]*/ = new double[2];        // Terminal horizon angles
        double[] d_hzn__meter /*[2]*/ = new double[2];     // Terminal horizon distances
        double[] h_e__meter /*[2]*/ = new double[2];       // Terminal effective heights

        warnings = null; /* *warnings = NO_WARNINGS; */    // Initialize to no warnings

        // initial input validation check - some validation occurs later in calculations
        int rtn = validateInputs.getValidateInputs(h_tx__meter, h_rx__meter, climate, time, location, situation, N_0, f__mhz, pol, epsilon, sigma, mdvar, warnings);
        warnings = validateInputs.getWarnings();
        if (rtn != ErrorEnum.SUCCESS.getCode()) return rtn;


        interValues.setD__km((pfl[0] * pfl[1]) / 1000);                                                                 /*  interValues->d__km = (pfl[0] * pfl[1]) / 1000; */

        int np = (int) pfl[0];       // number of points in the pfl                                                       /* int np = int(pfl[0]);  */

        // switch from percentages to ratios
        time = time / 100;                                                                                                /* time /= 100; */
        location = location / 100;                                                                                        /* situation /= 100; */
        situation = situation / 100;                                                                                      /* situation /= 100; */

        // compute the average path height, ignoring first and last 10%
        int p10 = (int) (0.1 * np);    // 10% of np                                                                     /* int p10 = int(0.1 * np);  */
        double h_sys__meter = 0;    // Height of the system above mean sea level

        /** TODO : заменено с исходного pfl[i + 2] */ for (int i = p10; i <= np - p10; i++) h_sys__meter = h_sys__meter + pfl[i + 1];                                 /* h_sys__meter += pfl[i + 2]; */

        h_sys__meter = h_sys__meter / (np - 2 * p10 + 1);


        Z_g = null;
        gamma_e = 0.0;
        N_s = 0.0;
        initializePointToPoint.InitializePointToPoint(f__mhz, h_sys__meter, N_0, pol, epsilon, sigma, Z_g, gamma_e, N_s);

        /** Достаём полученные в initializePointToPoint значения : */
        Z_g = initializePointToPoint.getZ_g();
        gamma_e = initializePointToPoint.getGamma_e();
        N_s = initializePointToPoint.getN_s();
        /** !Достаём полученные в initializePointToPoint значения */


        double[] h__meter = { h_tx__meter, h_rx__meter };                                                               /* double h__meter[2] = { h_tx__meter, h_rx__meter }; */
        delta_h__meter = 0.0;
        d__meter = 0.0;
        quickPfl.QuickPfl(pfl, gamma_e, h__meter, theta_hzn, d_hzn__meter, h_e__meter, delta_h__meter, d__meter);

        theta_hzn = quickPfl.getTheta_hzn();
        d_hzn__meter = quickPfl.getD_hzn__meter();
        h_e__meter = quickPfl.getH_e__meter();
        delta_h__meter = quickPfl.getDelta_h__meter();
        d__meter = quickPfl.getD__meter();


        // Reference attenuation, in dB
        double A_ref__db = 0;
        int propmode = ModeEnum.MODE__NOT_SET.getCode();
        rtn = longleyRice.LongleyRice(theta_hzn, f__mhz, Z_g, d_hzn__meter, h_e__meter, gamma_e, N_s, delta_h__meter,
                h__meter, d__meter, ModEnum.MODE__P2P.getCode(), A_ref__db, warnings, propmode);
        A_ref__db = longleyRice.getA_ref__db();
        warnings = longleyRice.getWarnings();
        propmode = longleyRice.getPropmode();
        if (rtn != ErrorEnum.SUCCESS.getCode()) return rtn;


        double A_fs__db = freeSpaceLoss.FreeSpaceLoss(d__meter, f__mhz);


        A__db = variability.Variability(time, location, situation, h_e__meter, delta_h__meter, f__mhz, d__meter, A_ref__db, climate,
                mdvar, warnings) + A_fs__db;
        warnings = variability.getWarnings();


        // Save off intermediate values
        interValues.setA_ref__db(A_ref__db);
        interValues.setA_fs__db(A_fs__db);
        interValues.setDelta_h__meter(delta_h__meter);
        interValues.setD_hzn__meter(d_hzn__meter);
        interValues.setH_e__meter(h_e__meter);
        interValues.setN_s(N_s);
        interValues.setTheta_hzn(theta_hzn);
        interValues.setMode(propmode);


        this.A__db = A__db;
        this.warningEnum = warnings;


        if (warnings != null) return ErrorEnum.SUCCESS_WITH_WARNINGS.getCode();


        return ErrorEnum.SUCCESS.getCode();
    }


    public double getA__db() {return A__db;}
    public WarningEnum getWarningEnum() {return warningEnum;}


}