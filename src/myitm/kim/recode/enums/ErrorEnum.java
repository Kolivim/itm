package myitm.kim.recode.enums;

public enum ErrorEnum {

    SUCCESS(0) ,   //  0
    NO_WARNINGS(0) ,   //  0
    SUCCESS_WITH_WARNINGS(1) , //  1

    ERROR__TX_TERMINAL_HEIGHT(1000) ,     //  1000            // TX terminal height is out of range
    ERROR__RX_TERMINAL_HEIGHT(1001) ,     //   1001           // RX terminal height is out of range
    ERROR__INVALID_RADIO_CLIMATE(1002) , //            1002    // Invalid value for radio climate
    ERROR__INVALID_TIME(1003) , //                     1003    // Time percentage is out of range
    ERROR__INVALID_LOCATION(1004) , //                  1004    // Location percentage is out of range
    ERROR__INVALID_SITUATION(1005) , //                 1005    // Situation percentage is out of range
    ERROR__INVALID_CONFIDENCE(1006) , //                1006    // Confidence percentage is out of range
    ERROR__INVALID_RELIABILITY(1007) , //               1007    // Reliability percentage is out of range
    ERROR__REFRACTIVITY(1008) , //                      1008    // Refractivity is out of range
    ERROR__FREQUENCY(1009) , //                         1009    // Frequency is out of range
    ERROR__POLARIZATION(1010) , //                      1010    // Invalid value for polarization
    ERROR__EPSILON(1011) , //                           1011    // Epsilon is out of range
    ERROR__SIGMA(1012) , //                             1012    // Sigma is out of range
    ERROR__GROUND_IMPEDANCE(1013) , //                  1013    // The imaginary portion of the complex impedance is larger than the real portion
    ERROR__MDVAR(1014) , //                             1014    // Invalid value for mode of variability
    ERROR__EFFECTIVE_EARTH(1016) , //                   1016    // Internally computed effective earth radius is invalid
    ERROR__PATH_DISTANCE(1017) , //                     1017    // Path distance is out of range
    ERROR__DELTA_H(1018) , //                           1018    // Delta H (terrain irregularity parameter) is out of range
    ERROR__TX_SITING_CRITERIA(1019) , //                1019    // Invalid value for TX siting criteria
    ERROR__RX_SITING_CRITERIA(1020) , //                1020    // Invalid value for RX siting criteria
    ERROR__SURFACE_REFRACTIVITY_SMALL(1021) , //        1021    // Internally computed surface refractivity value is too small
    ERROR__SURFACE_REFRACTIVITY_LARGE(1022);   //       1022    // Internally computed surface refractivity value is too large


    private int code;


    private ErrorEnum(int code) {this.code = code;}

    public int getCode() {return code;}

    public static ErrorEnum yourDecizion(int x) {
        ErrorEnum ret = null;
        for (ErrorEnum type : ErrorEnum.values()) if (type.getCode() == x) ret = type;
        return ret;
    }


}
