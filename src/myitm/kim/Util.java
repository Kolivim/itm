package myitm.kim;

public class Util {

    public static double fdim(double a, double b) {
        if (a <= b) return 0.0;
        return (a - b);
    }


    public static double dim(double x, double y) {
        return (x > y) ? (x - y) : 0;
    }


    public static double PI() {return 3.1415926535897932384;}
    public static int a_0__meter() {return 6370000;}
    public static int a_9000__meter() {return 9000000;}
    public static double THIRD() {return 1.0 / 3.0;}
    public static double SQRT2() {return Math.sqrt(2);}


}
