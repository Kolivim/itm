package myitm;

import myitm.kim.recode.enums.ClimateEnum;
import myitm.kim.recode.enums.ErrorEnum;
import myitm.kim.recode.enums.PolarizationEnum;
import myitm.kim.recode.enums.WarningEnum;

/**
 * Исходный класс ValidateInputs.cpp из https://github.com/Sciumo/itm/blob/master/src/ValidateInputs.cpp
 */
public class ValidateInputs {

    private WarningEnum warnings;


    public ValidateInputs() {}


    /*=============================================================================
         |
         |  Description:  Perform input parameter validation.  This function only
         |                applies to the set of variables common to both ITM
         |                point-to-point mode and area mode.
         |
         |        Input:  h_tx__meter    - Structural height of the TX, in meters
         |				  h_rx__meter    - Structural height of the RX, in meters
         |                climate        - Radio climate enum
         |                                      + 1 : CLIMATE__EQUATORIAL
         |                                      + 2 : CLIMATE__CONTINENTAL_SUBTROPICAL
         |                                      + 3 : CLIMATE__MARITIME_SUBTROPICAL
         |                                      + 4 : CLIMATE__DESERT
         |                                      + 5 : CLIMATE__CONTINENTAL_TEMPERATE
         |                                      + 6 : CLIMATE__MARITIME_TEMPERATE_OVER_LAND
         |                                      + 7 : CLIMATE__MARITIME_TEMPERATE_OVER_SEA
         |                time           - Time percentage, 0 < time < 100
         |                location       - Location percentage, 0 < location < 100
         |                situation      - Situation percentage, 0 < situation < 100
         |                N_0            - Refractivity, in N-Units
         |                f__mhz         - Frequency, in MHz
         |                pol            - Polarization
         |                                      + 0 : POLARIZATION__HORIZONTAL
         |                                      + 1 : POLARIZATION__VERTICAL
         |                epsilon        - Relative permittivity
         |                sigma          - Conductivity
         |                mdvar          - Mode of variability
         |
         |      Outputs:  warnings       - Warning messages
         |
         |      Returns:  [None]
         |
         *===========================================================================*/

    public int getValidateInputs(double h_tx__meter, double h_rx__meter, int climate, double time,
                       double location, double situation, double N_0, double f__mhz, int pol,
                       double epsilon, double sigma, int mdvar, WarningEnum warnings /* long *warnings */ ) {

        if (h_tx__meter < 1.0 || h_tx__meter > 1000.0) warnings = WarningEnum.WARN__TX_TERMINAL_HEIGHT;

        if (h_tx__meter < 0.5 || h_tx__meter > 3000.0) return ErrorEnum.ERROR__TX_TERMINAL_HEIGHT.getCode();

        if (h_rx__meter < 1.0 || h_rx__meter > 1000.0) warnings = WarningEnum.WARN__RX_TERMINAL_HEIGHT;

        if (h_rx__meter < 0.5 || h_rx__meter > 3000.0) return ErrorEnum.ERROR__RX_TERMINAL_HEIGHT.getCode();

        if (climate != ClimateEnum.CLIMATE__EQUATORIAL.getCode() &&
                climate != ClimateEnum.CLIMATE__CONTINENTAL_SUBTROPICAL.getCode() &&
                climate != ClimateEnum.CLIMATE__MARITIME_SUBTROPICAL.getCode() &&
                climate != ClimateEnum.CLIMATE__DESERT.getCode() &&
                climate != ClimateEnum.CLIMATE__CONTINENTAL_TEMPERATE.getCode() &&
                climate != ClimateEnum.CLIMATE__MARITIME_TEMPERATE_OVER_LAND.getCode() &&
                climate != ClimateEnum.CLIMATE__MARITIME_TEMPERATE_OVER_SEA.getCode())
            return ErrorEnum.ERROR__INVALID_RADIO_CLIMATE.getCode();

        if (N_0 < 250 || N_0 > 400) return ErrorEnum.ERROR__REFRACTIVITY.getCode();

        if (f__mhz < 40.0 || f__mhz > 10000.0) warnings = WarningEnum.WARN__FREQUENCY;

        if (f__mhz < 20 || f__mhz > 20000) return ErrorEnum.ERROR__FREQUENCY.getCode();

        if (pol != PolarizationEnum.POLARIZATION__HORIZONTAL.getCode() && pol != PolarizationEnum.POLARIZATION__VERTICAL.getCode()) return ErrorEnum.ERROR__POLARIZATION.getCode();

        if (epsilon < 1) return ErrorEnum.ERROR__EPSILON.getCode();

        if (sigma <= 0) return ErrorEnum.ERROR__SIGMA.getCode();

        if ((mdvar < 0) ||
                (mdvar > 3 && mdvar < 10) ||
                (mdvar > 13 && mdvar < 20) ||
                (mdvar > 23 && mdvar < 30) ||
                (mdvar > 33))
            return ErrorEnum.ERROR__MDVAR.getCode();

        if (situation <= 0 || situation >= 100) return ErrorEnum.ERROR__INVALID_SITUATION.getCode();

        if (time <= 0 || time >= 100) return ErrorEnum.ERROR__INVALID_TIME.getCode();

        if (location <= 0 || location >= 100) return ErrorEnum.ERROR__INVALID_LOCATION.getCode();


        this.warnings = warnings;


        return ErrorEnum.SUCCESS.getCode();
    }


    public WarningEnum getWarnings() {return warnings;}


}
