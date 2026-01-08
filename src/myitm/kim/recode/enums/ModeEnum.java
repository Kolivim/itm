package myitm.kim.recode.enums;

public enum ModeEnum {

    MODE__NOT_SET(0) ,
    MODE__LINE_OF_SIGHT(1) ,
    MODE__DIFFRACTION(2) ,
    MODE__TROPOSCATTER(3);

    private int code;


    private ModeEnum(int code) {this.code = code;}

    public int getCode() {return code;}

    public static ModeEnum yourDecizion(int x) {
        ModeEnum ret = null;
        for (ModeEnum type : ModeEnum.values()) if (type.getCode() == x) ret = type;
        return ret;
    }

}
