package myitm;

import myitm.kim.recode.enums.SitingEnum;
import myitm.kim.Util;

import static java.lang.Math.*;

/** InitializeArea.cpp */
public class InitializeArea {

    private double[] h_e__meter;

    private double[] d_hzn__meter;

    private double[] theta_hzn;


    public InitializeArea() {}


    /*=============================================================================
     |
     |  Description:  Initialize area mode calculations
     |
     |        Input:  site_criteria[2]  - Siting criteria of the terminals
     |                                      + 0 : SITING_CRITERIA__RANDOM
     |                                      + 1 : SITING_CRITERIA__CAREFUL
     |                                      + 2 : SITING_CRITERIA__VERY_CAREFUL
     |                gamma_e           - Curvature of the effective earth
     |                delta_h__meter    - Terrain irregularity parameter, in meters
     |                h__meter[2]       - Terminal structural heights, in meters
     |
     |      Outputs:  h_e__meter[2]     - Effective terminal heights, in meters
     |                d_hzn__meter[2]   - Terminal horizon distances, in meters
     |                theta_hzn[2]      - Terminal horizon angle
     |
     |      Returns:  [None]
     |
     *===========================================================================*/
    void InitializeArea(int[] site_criteria, double gamma_e, double delta_h__meter,
                        double[] h__meter, double[] h_e__meter, double[] d_hzn__meter,  double[] theta_hzn) {

        for (int i = 0; i < 2; i++) {

            if (site_criteria[i] == SitingEnum.SITING_CRITERIA__RANDOM.getCode()) {
                h_e__meter[i] = h__meter[i];
            } else {

                double B;

                if (site_criteria[i] == SitingEnum.SITING_CRITERIA__CAREFUL.getCode()) {
                    B = 4.0;
                } else { // SITING_CRITERIA__VERY_CAREFUL
                    B = 9.0;
                }

                if (h__meter[i] < 5.0) B = B * sin(0.1 * Util.PI() * h__meter[i]);

                // [Algorithm, Eqn 3.2]
                h_e__meter[i] = h__meter[i] + (1.0 + B) * exp(-min(20.0, 2.0 * h__meter[i] / max(1e-3, delta_h__meter)));

            }

            double d_Ls__meter = sqrt(2.0 * h_e__meter[i] / gamma_e);

            // [Algorithm, Eqn 3.3]
            double H_3__meter = 5;
            d_hzn__meter[i] = d_Ls__meter * exp(-0.07 * sqrt(delta_h__meter / max(h_e__meter[i], H_3__meter)));

            // [Algorithm, Eqn 3.4]
            theta_hzn[i] = (0.65 * delta_h__meter * (d_Ls__meter / d_hzn__meter[i] - 1.0) - 2.0 * h_e__meter[i]) / d_Ls__meter;


            /** : */
            this.h_e__meter = h_e__meter;
            this.d_hzn__meter = d_hzn__meter;
            this.theta_hzn = theta_hzn;
            /** ! */

        }
    }


    public double[] getH_e__meter() {return h_e__meter;}
    public double[] getD_hzn__meter() {return d_hzn__meter;}
    public double[] getTheta_hzn() {return theta_hzn;}


}
