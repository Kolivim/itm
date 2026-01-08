package myitm.kim.recode.enums;

public enum PolarizationEnum {

    POLARIZATION__HORIZONTAL(0) ,
    POLARIZATION__VERTICAL(1);

    private int code;


    private PolarizationEnum(int code) {this.code = code;}

    public int getCode() {return code;}

    public static PolarizationEnum yourDecizion(int x) {
        PolarizationEnum ret = null;
        for (PolarizationEnum type : PolarizationEnum.values()) if (type.getCode() == x) ret = type;
        return ret;
    }

}
