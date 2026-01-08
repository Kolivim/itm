package myitm.kim.recode;

public enum UnionEnum {


    /** Error : */
    SUCCESS ,   //  0
    NO_WARNINGS ,   //  0
    SUCCESS_WITH_WARNINGS , //  1

    ERROR__TX_TERMINAL_HEIGHT ,     //  1000            // TX terminal height is out of range
    ERROR__RX_TERMINAL_HEIGHT ,     //   1001           // RX terminal height is out of range
    ERROR__INVALID_RADIO_CLIMATE, //            1002    // Invalid value for radio climate
    ERROR__INVALID_TIME , //                     1003    // Time percentage is out of range
    ERROR__INVALID_LOCATION , //                  1004    // Location percentage is out of range
    ERROR__INVALID_SITUATION , //                 1005    // Situation percentage is out of range
    ERROR__INVALID_CONFIDENCE , //                1006    // Confidence percentage is out of range
    ERROR__INVALID_RELIABILITY , //               1007    // Reliability percentage is out of range
    ERROR__REFRACTIVITY , //                      1008    // Refractivity is out of range
    ERROR__FREQUENCY , //                         1009    // Frequency is out of range
    ERROR__POLARIZATION , //                      1010    // Invalid value for polarization
    ERROR__EPSILON , //                           1011    // Epsilon is out of range
    ERROR__SIGMA , //                             1012    // Sigma is out of range
    ERROR__GROUND_IMPEDANCE , //                  1013    // The imaginary portion of the complex impedance is larger than the real portion
    ERROR__MDVAR , //                             1014    // Invalid value for mode of variability
    ERROR__EFFECTIVE_EARTH , //                   1016    // Internally computed effective earth radius is invalid
    ERROR__PATH_DISTANCE , //                     1017    // Path distance is out of range
    ERROR__DELTA_H , //                           1018    // Delta H (terrain irregularity parameter) is out of range
    ERROR__TX_SITING_CRITERIA , //                1019    // Invalid value for TX siting criteria
    ERROR__RX_SITING_CRITERIA , //                1020    // Invalid value for RX siting criteria
    ERROR__SURFACE_REFRACTIVITY_SMALL , //        1021    // Internally computed surface refractivity value is too small
    ERROR__SURFACE_REFRACTIVITY_LARGE,   //       1022    // Internally computed surface refractivity value is too large
    /** !Error */


    /** Warning : */
    WARN__TX_TERMINAL_HEIGHT ,  //          0x0001 /**< TX terminal height is near its limits */
    WARN__RX_TERMINAL_HEIGHT ,  //          0x0002 /**< RX terminal height is near its limits */
    WARN__FREQUENCY ,           //          0x0004 /**< Frequency is near its limits */
    WARN__PATH_DISTANCE_TOO_BIG_1 , //      0x0008 /**< Path distance is near its upper limit */
    WARN__PATH_DISTANCE_TOO_BIG_2 , //      0x0010 /**< Path distance is large - care must be taken with result */
    WARN__PATH_DISTANCE_TOO_SMALL_1 , //    0x0020 /**< Path distance is near its lower limit */
    WARN__PATH_DISTANCE_TOO_SMALL_2 , //    0x0040 /**< Path distance is small - care must be taken with result */
    WARN__TX_HORIZON_ANGLE ,          //    0x0080 /**< TX horizon angle is large - small angle approximations could break down */
    WARN__RX_HORIZON_ANGLE ,          //    0x0100 /**< RX horizon angle is large - small angle approximations could break down */
    WARN__TX_HORIZON_DISTANCE_1 ,     //    0x0200 /**< TX horizon distance is less than 1/10 of the smooth earth horizon distance */
    WARN__RX_HORIZON_DISTANCE_1 ,     //    0x0400 /**< RX horizon distance is less than 1/10 of the smooth earth horizon distance */
    WARN__TX_HORIZON_DISTANCE_2 ,     //    0x0800 /**< TX horizon distance is greater than 3 times the smooth earth horizon distance */
    WARN__RX_HORIZON_DISTANCE_2 ,     //    0x1000 /**< RX horizon distance is greater than 3 times the smooth earth horizon distance */
    WARN__EXTREME_VARIABILITIES ,     //    0x2000 /**< One of the provided variabilities is located far in the tail of its distribution */
    WARN__SURFACE_REFRACTIVITY        //    0x4000 /**< Internally computed surface refractivity value is small - care must be taken with result */
    /** !Warning */


}
