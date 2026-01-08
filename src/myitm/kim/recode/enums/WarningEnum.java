package myitm.kim.recode.enums;

public enum WarningEnum {


    WARN__TX_TERMINAL_HEIGHT("0x0001") ,            /**< TX terminal height is near its limits */
    WARN__RX_TERMINAL_HEIGHT("0x0002") ,            /**< RX terminal height is near its limits */
    WARN__FREQUENCY("0x0004") ,                     /**< Frequency is near its limits */
    WARN__PATH_DISTANCE_TOO_BIG_1("0x0008") ,       /**< Path distance is near its upper limit */
    WARN__PATH_DISTANCE_TOO_BIG_2("0x0010") ,       /**< Path distance is large - care must be taken with result */
    WARN__PATH_DISTANCE_TOO_SMALL_1("0x0020") ,     /**< Path distance is near its lower limit */
    WARN__PATH_DISTANCE_TOO_SMALL_2("0x0040") ,     /**< Path distance is small - care must be taken with result */
    WARN__TX_HORIZON_ANGLE("0x0080") ,              /**< TX horizon angle is large - small angle approximations could break down */
    WARN__RX_HORIZON_ANGLE("0x0100") ,              /**< RX horizon angle is large - small angle approximations could break down */
    WARN__TX_HORIZON_DISTANCE_1("0x0200") ,         /**< TX horizon distance is less than 1/10 of the smooth earth horizon distance */
    WARN__RX_HORIZON_DISTANCE_1("0x0400") ,         /**< RX horizon distance is less than 1/10 of the smooth earth horizon distance */
    WARN__TX_HORIZON_DISTANCE_2("0x0800") ,         /**< TX horizon distance is greater than 3 times the smooth earth horizon distance */
    WARN__RX_HORIZON_DISTANCE_2("0x1000") ,         /**< RX horizon distance is greater than 3 times the smooth earth horizon distance */
    WARN__EXTREME_VARIABILITIES("0x2000") ,         /**< One of the provided variabilities is located far in the tail of its distribution */
    WARN__SURFACE_REFRACTIVITY("0x4000");           /**< Internally computed surface refractivity value is small - care must be taken with result */


    private String code;


    private WarningEnum(String code) {this.code = code;}

    public String getCode() {return code;}

    public static WarningEnum yourDecizion(String x) {
        WarningEnum ret = null;
        for (WarningEnum type : WarningEnum.values()) if (type.getCode().equals(x)) ret = type;
        return ret;
    }

}
