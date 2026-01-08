package myitm.kim.recode.enums;

import java.io.Serializable;

public enum ClimateEnum implements Serializable {

    /** List of valid radio climates */
    CLIMATE__EQUATORIAL(1) ,
    CLIMATE__CONTINENTAL_SUBTROPICAL(2) ,
    CLIMATE__MARITIME_SUBTROPICAL(3) ,
    CLIMATE__DESERT(4) ,
    CLIMATE__CONTINENTAL_TEMPERATE(5) ,
    CLIMATE__MARITIME_TEMPERATE_OVER_LAND(6) ,
    CLIMATE__MARITIME_TEMPERATE_OVER_SEA(7);

    private int code;


    private ClimateEnum(int code) {this.code = code;}

    public int getCode() {return code;}

    public static ClimateEnum yourDecizion(int x) {
        ClimateEnum ret = null;
        for (ClimateEnum type : ClimateEnum.values()) if (type.getCode() == x) ret = type;
        return ret;
    }

}
