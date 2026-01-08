package myitm.kim.recode.enums;

public enum RootModeEnum {

    SINGLE_MESSAGE_MODE(0) ,
    ACCIDENTAL_MODE(1) ,
    MOBILE_MODE(2) ,
    BROADCAST_MODE(3);


    private int code;


    private RootModeEnum(int code) {this.code = code;}

    public int getCode() {return code;}

    public static RootModeEnum yourDecizion(int x) {
        RootModeEnum ret = null;
        for (RootModeEnum type : RootModeEnum.values()) if (type.getCode() == x) ret = type;
        return ret;
    }

}
