package myitm.kim.recode.enums;

public enum SitingEnum {

    SITING_CRITERIA__RANDOM(0) ,
    SITING_CRITERIA__CAREFUL(1) ,
    SITING_CRITERIA__VERY_CAREFUL(2);

    private int code;


    private SitingEnum(int code) {this.code = code;}

    public int getCode() {return code;}

    public static SitingEnum yourDecizion(int x) {
        SitingEnum ret = null;
        for (SitingEnum type : SitingEnum.values()) if (type.getCode() == x) ret = type;
        return ret;
    }

}
