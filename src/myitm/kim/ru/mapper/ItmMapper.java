package myitm.kim.ru.mapper;

import java.util.ArrayList;

public class ItmMapper {


    /** Первым значением массива записывается количество точек, вторым значением массива - шаг между точками, далее сам массив записывается */
    public static double[] getItmArray(ArrayList<Double> heightsList, double step) {

        double[] heightsArray = new double[heightsList.size() + 2];

        heightsArray[0] = heightsList.size();
        heightsArray[1] = step;

        int k = 2;
        for (int i = 0; i < heightsList.size(); i++) {
            heightsArray[k] = heightsList.get(i);
            k++;
        }

        return heightsArray;
    }


    /** Принято что в 1 пикселе содержится 0.000264583333333334 метра */
    public static double getStepInMetr(double step) {
        return step * 0.000264583333333334;
    }


}
