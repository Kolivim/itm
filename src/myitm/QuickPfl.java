package myitm;

import myitm.kim.Util;

import static java.lang.Math.*;

/**
 * Исходный класс QuickPfl.cpp из https://github.com/Sciumo/itm/blob/master/src/QuickPfl.cpp
 */
public class QuickPfl {

    private double[] theta_hzn;

    private double[] d_hzn__meter;

    private double[] h_e__meter;

    private double delta_h__meter;

    private double d__meter;


    private FindHorizons findHorizons = new FindHorizons();

    private ComputeDeltaH computeDeltaH = new ComputeDeltaH();

    private LinearLeastSquaresFit linearLeastSquaresFit = new LinearLeastSquaresFit();


    public QuickPfl() {}


    /*=============================================================================
         |
         |  Description:  Extract parameters from the terrain pfl
         |
         |        Input:  pfl[2]            - Terrain data in pfl format
         |                gamma_e           - Effective earth curvature
         |                h__meter[2]       - Terminal structural heights, in meters
         |
         |      Outputs:  theta_hzn[2]      - Terminal horizon angles
         |                d_hzn__meter[2]   - Terminal horizon distances, in meters
         |                h_e__meter[2]     - Effective terminal heights, in meters
         |                delta_h__meter    - Terrain irregularity parameter
         |                d__meter          - Path distance, in meters
         |
         |      Returns:  [None]
         |
         *===========================================================================*/

    void QuickPfl(double[] pfl, double gamma_e, double[] h__meter,
                  double[] theta_hzn, double[] d_hzn__meter, double[] h_e__meter, double delta_h__meter, double d__meter){
            //    double theta_hzn[2], double[] d_hzn__meter[2], double h_e__meter[2], double *delta_h__meter, double *d__meter){

        double fit_tx, fit_rx, q;
        double d_start__meter;
        double d_end__meter;

        d__meter = pfl[0] * pfl[1];

        int np = (int) pfl[0];                                                                                          /* int(pfl[0]); */

        double a_e__meter = 1 / gamma_e;        // effective earth radius


        findHorizons.FindHorizons(pfl, a_e__meter, h__meter, theta_hzn, d_hzn__meter);
        theta_hzn = findHorizons.getTheta_hzn();
        d_hzn__meter = findHorizons.getD_hzn__meter();


        d_start__meter = min(15.0 * h__meter[0], 0.1 * d_hzn__meter[0]);             // take lesser: 10% of horizon distance or 15x terminal height
        d_end__meter = d__meter - min(15.0 * h__meter[1], 0.1 * d_hzn__meter[1]);    // << ditto, but measured from the far end of the link >>

        delta_h__meter = computeDeltaH.ComputeDeltaH(pfl, d_start__meter, d_end__meter);


        if (d_hzn__meter[0] + d_hzn__meter[1] > 1.5 * d__meter) {
            // The combined horizon distance is at least 50% larger than the total path distance -> so we are well within the line-of-sight range

            fit_tx = 0.0;
            fit_rx = 0.0;
            linearLeastSquaresFit.LinearLeastSquaresFit(pfl, d_start__meter, d_end__meter, fit_tx, fit_rx);
            fit_tx = linearLeastSquaresFit.getFit_y1();
            fit_rx = linearLeastSquaresFit.getFit_y2();

            h_e__meter[0] = h__meter[0] + Util.fdim(pfl[2], fit_tx);
            /* TODO : заменено с исходного pfl[np + 2] */ h_e__meter[1] = h__meter[1] + Util.fdim(pfl[np + 1], fit_rx);

            for (int i = 0; i < 2; i++) d_hzn__meter[i] = sqrt(2.0 * h_e__meter[i] * a_e__meter) * exp(-0.07 * sqrt(delta_h__meter / max(h_e__meter[i], 5.0)));

            double combined_horizons__meter = d_hzn__meter[0] + d_hzn__meter[1];


            if (combined_horizons__meter <= d__meter) {

                q = pow(d__meter / combined_horizons__meter, 2);

                for (int i = 0; i < 2; i++) {
                    h_e__meter[i] = h_e__meter[i] * q;
                    d_hzn__meter[i] = sqrt(2.0 * h_e__meter[i] * a_e__meter) * exp(-0.07 * sqrt(delta_h__meter / max(h_e__meter[i], 5.0)));
                }

            }


            for (int i = 0; i < 2; i++) {
                q = sqrt(2.0 * h_e__meter[i] * a_e__meter);
                theta_hzn[i] = (0.65 * delta_h__meter * (q / d_hzn__meter[i] - 1.0) - 2.0 * h_e__meter[i]) / q;
            }

        } else {
            double dummy = 0;

            fit_tx = 0.0;
            fit_rx = 0.0;

            linearLeastSquaresFit.LinearLeastSquaresFit(pfl, d_start__meter, 0.9 * d_hzn__meter[0], fit_tx, dummy);
            fit_tx = linearLeastSquaresFit.getFit_y1();
            dummy = linearLeastSquaresFit.getFit_y2();
            h_e__meter[0] = h__meter[0] + Util.fdim(pfl[2], fit_tx);

            linearLeastSquaresFit.LinearLeastSquaresFit(pfl, d__meter - 0.9 * d_hzn__meter[1], d_end__meter, dummy, fit_rx);
            dummy = linearLeastSquaresFit.getFit_y1();
            fit_rx = linearLeastSquaresFit.getFit_y2();
            /* TODO : заменено с исходного Util.fdim(pfl[np + 2] */ h_e__meter[1] = h__meter[1] + Util.fdim(pfl[np + 1], fit_rx);
        }


        /** : */
        this.theta_hzn = theta_hzn;
        this.d_hzn__meter = d_hzn__meter;
        this.h_e__meter = h_e__meter;
        this.delta_h__meter = delta_h__meter;
        this.d__meter = d__meter;
        /** ! */


    }


    public double[] getTheta_hzn() {return theta_hzn;}
    public double[] getD_hzn__meter() {return d_hzn__meter;}
    public double[] getH_e__meter() {return h_e__meter;}
    public double getDelta_h__meter() {return delta_h__meter;}
    public double getD__meter() {return d__meter;}


}
