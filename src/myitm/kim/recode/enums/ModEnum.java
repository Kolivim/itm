package myitm.kim.recode.enums;

public enum ModEnum {

    MODE__P2P(0) ,
    MODE__AREA(1);

    private int code;


    private ModEnum(int code) {this.code = code;}

    public int getCode() {return code;}

    public static ModEnum yourDecizion(int x) {
        ModEnum ret = null;
        for (ModEnum type : ModEnum.values()) if (type.getCode() == x) ret = type;
        return ret;
    }

}
