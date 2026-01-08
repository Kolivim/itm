package myitm;

import myitm.kim.recode.IntermediateValues;
import myitm.kim.recode.enums.*;
import myitm.kim.recode.complex.Complex;

/** itm_area.cpp */
public class ItmArea {

    private double A_db_ITM_AREA_TLS;
    private WarningEnum warnings_ITM_AREA_TLS;

    private double A_db_ITM_AREA_TLS_Ex;
    private WarningEnum warnings_ITM_AREA_TLS_Ex;

    private double A_db_ITM_AREA_CR;
    private WarningEnum warnings_ITM_AREA_CR;

    private double A_db_ITM_AREA_CR_Ex;
    private WarningEnum warnings_ITM_AREA_CR_Ex;


    private ValidateInputs validateInputs = new ValidateInputs();

    private InitializePointToPoint initializePointToPoint = new InitializePointToPoint();

    private InitializeArea initializeArea = new InitializeArea();

    private LongleyRice longleyRice = new LongleyRice();

    private FreeSpaceLoss freeSpaceLoss = new FreeSpaceLoss();

    private Variability variability = new Variability();


     /*=============================================================================
     |
     |  Description:  The ITS Irregular Terrain Model (ITM).  This function
     |                exposes area mode functionality, with variability
     |                specified with time/location/situation (TLS).
     |
     |        Input:  h_tx__meter       - Structural height of the TX, in meters
     |                h_rx__meter       - Structural height of the RX, in meters
     |                tx_site_criteria  - Siting criteria of the TX
     |                                      + 0 : SITING_CRITERIA__RANDOM
     |                                      + 1 : SITING_CRITERIA__CAREFUL
     |                                      + 2 : SITING_CRITERIA__VERY_CAREFUL
     |                rx_site_criteria  - Siting criteria of the RX
     |                                      + 0 : SITING_CRITERIA__RANDOM
     |                                      + 1 : SITING_CRITERIA__CAREFUL
     |                                      + 2 : SITING_CRITERIA__VERY_CAREFUL
     |                d__km             - Path distance, in km
     |                delta_h__meter    - Terrain irregularity parameter
     |                climate           - Radio climate
     |                                      + 1 : CLIMATE__EQUATORIAL
     |                                      + 2 : CLIMATE__CONTINENTAL_SUBTROPICAL
     |                                      + 3 : CLIMATE__MARITIME_SUBTROPICAL
     |                                      + 4 : CLIMATE__DESERT
     |                                      + 5 : CLIMATE__CONTINENTAL_TEMPERATE
     |                                      + 6 : CLIMATE__MARITIME_TEMPERATE_OVER_LAND
     |                                      + 7 : CLIMATE__MARITIME_TEMPERATE_OVER_SEA
     |                N_0               - Refractivity, in N-Units
     |                f__mhz            - Frequency, in MHz
     |                pol               - Polarization
     |                                      + 0 : POLARIZATION__HORIZONTAL
     |                                      + 1 : POLARIZATION__VERTICAL
     |                epsilon           - Relative permittivity
     |                sigma             - Conductivity
     |                mdvar             - Mode of variability
     |                time              - Time percentage, 0 < time < 100
     |                location          - Location percentage, 0 < location < 100
     |                situation         - Situation percentage, 0 < situation < 100
     |
     |      Outputs:  A__db             - Basic transmission loss, in dB
     |                warnings          - Warning flags
     |
     |      Returns:  error             - Error code
     |
     *===========================================================================*/
    int ITM_AREA_TLS(double h_tx__meter, double h_rx__meter, int tx_site_criteria, int rx_site_criteria, double d__km,
                     double delta_h__meter, int climate, double N_0, double f__mhz, int pol, double epsilon, double sigma,
                     int mdvar, double time, double location, double situation, double A__db, WarningEnum warnings) {

        IntermediateValues interValues = new IntermediateValues();

        int toReturn = ITM_AREA_TLS_Ex(h_tx__meter, h_rx__meter, tx_site_criteria, rx_site_criteria, d__km, delta_h__meter, climate,
                N_0, f__mhz, pol, epsilon, sigma, mdvar, time, location, situation, A__db, warnings, interValues);

        A_db_ITM_AREA_TLS = A_db_ITM_AREA_TLS_Ex;
        warnings_ITM_AREA_TLS = warnings_ITM_AREA_TLS_Ex;

        return toReturn;
    }


    /*=============================================================================
     |
     |  Description:  The ITS Irregular Terrain Model (ITM).  This function
     |                exposes area mode functionality, with variability
     |                specified with time/location/situation (TLS)
     |
     |        Input:  h_tx__meter       - Structural height of the TX, in meters
     |                h_rx__meter       - Structural height of the RX, in meters
     |                tx_site_criteria  - Siting criteria of the TX
     |                                      + 0 : SITING_CRITERIA__RANDOM
     |                                      + 1 : SITING_CRITERIA__CAREFUL
     |                                      + 2 : SITING_CRITERIA__VERY_CAREFUL
     |                rx_site_criteria  - Siting criteria of the RX
     |                                      + 0 : SITING_CRITERIA__RANDOM
     |                                      + 1 : SITING_CRITERIA__CAREFUL
     |                                      + 2 : SITING_CRITERIA__VERY_CAREFUL
     |                d__km             - Path distance, in km
     |                delta_h__meter    - Terrain irregularity parameter
     |                climate           - Radio climate
     |                                      + 1 : CLIMATE__EQUATORIAL
     |                                      + 2 : CLIMATE__CONTINENTAL_SUBTROPICAL
     |                                      + 3 : CLIMATE__MARITIME_SUBTROPICAL
     |                                      + 4 : CLIMATE__DESERT
     |                                      + 5 : CLIMATE__CONTINENTAL_TEMPERATE
     |                                      + 6 : CLIMATE__MARITIME_TEMPERATE_OVER_LAND
     |                                      + 7 : CLIMATE__MARITIME_TEMPERATE_OVER_SEA
     |                N_0               - Refractivity, in N-Units
     |                f__mhz            - Frequency, in MHz
     |                pol               - Polarization
     |                                      + 0 : POLARIZATION__HORIZONTAL
     |                                      + 1 : POLARIZATION__VERTICAL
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
    int ITM_AREA_TLS_Ex(double h_tx__meter, double h_rx__meter, int tx_site_criteria, int rx_site_criteria, double d__km,
                        double delta_h__meter, int climate, double N_0, double f__mhz, int pol, double epsilon, double sigma,
                        int mdvar, double time, double location, double situation, double A__db, WarningEnum warnings,
                        IntermediateValues interValues) {

        warnings = null;


        // inital input validation check - some validation occurs later in calculations
        int rtn = validateInputs.getValidateInputs(h_tx__meter, h_rx__meter, climate, time, location, situation, N_0, f__mhz, pol, epsilon, sigma, mdvar, warnings);
        warnings = validateInputs.getWarnings();
        if (rtn != ErrorEnum.SUCCESS.getCode()) return rtn;


        // switch from percentages to ratios
        time = time / 100;
        location = location / 100;
        situation = situation / 100;

        // additional area mode parameter validation checks
        if (d__km <= 0) return ErrorEnum.ERROR__PATH_DISTANCE.getCode();
        if (delta_h__meter < 0) return ErrorEnum.ERROR__DELTA_H.getCode();
        if (tx_site_criteria != SitingEnum.SITING_CRITERIA__RANDOM.getCode() &&
                tx_site_criteria != SitingEnum.SITING_CRITERIA__CAREFUL.getCode() &&
                tx_site_criteria != SitingEnum.SITING_CRITERIA__VERY_CAREFUL.getCode())
            return ErrorEnum.ERROR__TX_SITING_CRITERIA.getCode();
        if (rx_site_criteria != SitingEnum.SITING_CRITERIA__RANDOM.getCode() &&
                rx_site_criteria != SitingEnum.SITING_CRITERIA__CAREFUL.getCode() &&
                rx_site_criteria != SitingEnum.SITING_CRITERIA__VERY_CAREFUL.getCode())
            return ErrorEnum.ERROR__RX_SITING_CRITERIA.getCode();


        int[] site_criteria = { tx_site_criteria, rx_site_criteria };
        double[] h__meter = { h_tx__meter, h_rx__meter };
        interValues.setD__km(d__km);

        double[] theta_hzn = new double[2];
        double[] d_hzn__meter = new double[2];
        double[] h_e__meter = new double[2];
        Complex Z_g;
        double N_s;
        double gamma_e;
        double A_ref__db = 0;


        /** : */
        Z_g = new Complex();
        gamma_e = 0;
        N_s = 0;
        /** ! */
        initializePointToPoint.InitializePointToPoint(f__mhz, 0.0, N_0, pol, epsilon, sigma, Z_g, gamma_e, N_s);
        Z_g = initializePointToPoint.getZ_g();
        gamma_e = initializePointToPoint.getGamma_e();
        N_s = initializePointToPoint.getN_s();


        initializeArea.InitializeArea(site_criteria, gamma_e, delta_h__meter, h__meter, h_e__meter, d_hzn__meter, theta_hzn);
        h_e__meter = initializeArea.getH_e__meter();
        d_hzn__meter = initializeArea.getD_hzn__meter();
        theta_hzn = initializeArea.getTheta_hzn();


        double d__meter = d__km * 1000;
        int propmode = ModeEnum.MODE__NOT_SET.getCode();
        rtn = longleyRice.LongleyRice(theta_hzn, f__mhz, Z_g, d_hzn__meter, h_e__meter, gamma_e, N_s, delta_h__meter,
                h__meter, d__meter, ModEnum.MODE__AREA.getCode(), A_ref__db, warnings, propmode);
        A_ref__db = longleyRice.getA_ref__db();
        warnings = longleyRice.getWarnings();
        propmode = longleyRice.getPropmode();
        if (rtn != ErrorEnum.SUCCESS.getCode()) return rtn;


        double A_fs__db = freeSpaceLoss.FreeSpaceLoss(d__meter, f__mhz);


        A__db = A_fs__db + variability.Variability(time, location, situation, h_e__meter, delta_h__meter, f__mhz,
                d__meter, A_ref__db, climate, mdvar, warnings);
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


        if (warnings != null) return ErrorEnum.SUCCESS_WITH_WARNINGS.getCode();


        A_db_ITM_AREA_TLS_Ex = A__db;
        warnings_ITM_AREA_TLS_Ex = warnings;


        return ErrorEnum.SUCCESS.getCode();
    }


    /*=============================================================================
     |
     |  Description:  The ITS Irregular Terrain Model (ITM).  This function
     |                exposes area mode functionality, with variability
     |               specified with confidence/reliability (CR).
     |
     |        Input:  h_tx__meter       - Structural height of the TX, in meters
     |                h_rx__meter       - Structural height of the RX, in meters
     |                tx_site_criteria  - Siting criteria of the TX
     |                                      + 0 : SITING_CRITERIA__RANDOM
     |                                      + 1 : SITING_CRITERIA__CAREFUL
     |                                      + 2 : SITING_CRITERIA__VERY_CAREFUL
     |                rx_site_criteria  - Siting criteria of the RX
     |                                      + 0 : SITING_CRITERIA__RANDOM
     |                                      + 1 : SITING_CRITERIA__CAREFUL
     |                                      + 2 : SITING_CRITERIA__VERY_CAREFUL
     |                d__km             - Path distance, in km
     |                delta_h__meter    - Terrain irregularity parameter
     |                climate           - Radio climate
     |                                      + 1 : CLIMATE__EQUATORIAL
     |                                      + 2 : CLIMATE__CONTINENTAL_SUBTROPICAL
     |                                      + 3 : CLIMATE__MARITIME_SUBTROPICAL
     |                                      + 4 : CLIMATE__DESERT
     |                                      + 5 : CLIMATE__CONTINENTAL_TEMPERATE
     |                                      + 6 : CLIMATE__MARITIME_TEMPERATE_OVER_LAND
     |                                      + 7 : CLIMATE__MARITIME_TEMPERATE_OVER_SEA
     |                N_0               - Refractivity, in N-Units
     |                f__mhz            - Frequency, in MHz
     |                pol               - Polarization
     |                                      + 0 : POLARIZATION__HORIZONTAL
     |                                      + 1 : POLARIZATION__VERTICAL
     |                epsilon           - Relative permittivity
     |                sigma             - Conductivity
     |                mdvar             - Mode of variability
     |                confidence        - Confidence percentage, 0 < confidence < 100
     |                reliability       - Reliability percentage, 0 < reliability < 100
     |
     |      Outputs:  A__db             - Basic transmission loss, in dB
     |                warnings          - Warning flags
     |
     |      Returns:  error             - Error code
     |
     *===========================================================================*/
    int ITM_AREA_CR(double h_tx__meter, double h_rx__meter, int tx_site_criteria, int rx_site_criteria, double d__km,
                    double delta_h__meter, int climate, double N_0, double f__mhz, int pol, double epsilon, double sigma,
                    int mdvar, double confidence, double reliability, double A__db, WarningEnum warnings) {

        IntermediateValues interValues = new IntermediateValues();

        int rtn = ITM_AREA_TLS_Ex(h_tx__meter, h_rx__meter, tx_site_criteria, rx_site_criteria, d__km,
                delta_h__meter, climate, N_0, f__mhz, pol, epsilon, sigma,
                mdvar, reliability, 50, confidence, A__db, warnings, interValues);


        A_db_ITM_AREA_CR = A_db_ITM_AREA_TLS_Ex;
        warnings_ITM_AREA_CR = warnings_ITM_AREA_TLS_Ex;


        // convert TLS error codes for time and situation into CR error codes for confidence and reliability, if needed
        if (rtn == ErrorEnum.ERROR__INVALID_TIME.getCode())
            return ErrorEnum.ERROR__INVALID_RELIABILITY.getCode();
        if (rtn == ErrorEnum.ERROR__INVALID_SITUATION.getCode()) {
            return ErrorEnum.ERROR__INVALID_CONFIDENCE.getCode();
        } else {
            return rtn;
        }

    }


    /*=============================================================================
     |
     |  Description:  The ITS Irregular Terrain Model (ITM).  This function
     |                exposes area mode functionality, with variability
     |               specified with confidence/reliability (CR).
     |
     |        Input:  h_tx__meter       - Structural height of the TX, in meters
     |                h_rx__meter       - Structural height of the RX, in meters
     |                tx_site_criteria  - Siting criteria of the TX
     |                                      + 0 : SITING_CRITERIA__RANDOM
     |                                      + 1 : SITING_CRITERIA__CAREFUL
     |                                      + 2 : SITING_CRITERIA__VERY_CAREFUL
     |                rx_site_criteria  - Siting criteria of the RX
     |                                      + 0 : SITING_CRITERIA__RANDOM
     |                                      + 1 : SITING_CRITERIA__CAREFUL
     |                                      + 2 : SITING_CRITERIA__VERY_CAREFUL
     |                d__km             - Path distance, in km
     |                delta_h__meter    - Terrain irregularity parameter
     |                climate           - Radio climate
     |                                      + 1 : CLIMATE__EQUATORIAL
     |                                      + 2 : CLIMATE__CONTINENTAL_SUBTROPICAL
     |                                      + 3 : CLIMATE__MARITIME_SUBTROPICAL
     |                                      + 4 : CLIMATE__DESERT
     |                                      + 5 : CLIMATE__CONTINENTAL_TEMPERATE
     |                                      + 6 : CLIMATE__MARITIME_TEMPERATE_OVER_LAND
     |                                      + 7 : CLIMATE__MARITIME_TEMPERATE_OVER_SEA
     |                N_0               - Refractivity, in N-Units
     |                f__mhz            - Frequency, in MHz
     |                pol               - Polarization
     |                                      + 0 : POLARIZATION__HORIZONTAL
     |                                      + 1 : POLARIZATION__VERTICAL
     |                epsilon           - Relative permittivity
     |                sigma             - Conductivity
     |                mdvar             - Mode of variability
     |                confidence        - Confidence percentage, 0 < confidence < 100
     |                reliability       - Reliability percentage, 0 < reliability < 100
     |
     |      Outputs:  A__db             - Basic transmission loss, in dB
     |                warnings          - Warning flags
     |                interValues       - Struct of intermediate values
     |
     |      Returns:  error             - Error code
     |
     *===========================================================================*/
    int ITM_AREA_CR_Ex(double h_tx__meter, double h_rx__meter, int tx_site_criteria, int rx_site_criteria, double d__km,
                       double delta_h__meter, int climate, double N_0, double f__mhz, int pol, double epsilon, double sigma,
                       int mdvar, double confidence, double reliability, double A__db, WarningEnum warnings, IntermediateValues interValues) {

        int rtn = ITM_AREA_TLS_Ex(h_tx__meter, h_rx__meter, tx_site_criteria, rx_site_criteria, d__km,
                delta_h__meter, climate, N_0, f__mhz, pol, epsilon, sigma,
                mdvar, reliability, 50, confidence, A__db, warnings, interValues);

        A_db_ITM_AREA_CR_Ex = A_db_ITM_AREA_TLS_Ex;
        warnings_ITM_AREA_CR_Ex = warnings_ITM_AREA_TLS_Ex;


        // convert TLS error codes for time and situation into CR error codes for confidence and reliability, if needed
        if (rtn == ErrorEnum.ERROR__INVALID_TIME.getCode()) return ErrorEnum.ERROR__INVALID_RELIABILITY.getCode();

        if (rtn == ErrorEnum.ERROR__INVALID_SITUATION.getCode()) {
            return ErrorEnum.ERROR__INVALID_CONFIDENCE.getCode();
        } else {
            return rtn;
        }

    }


}
