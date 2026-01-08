import java.io.IOException;
import myitm.ItmP2P;
import myitm.kim.recode.IntermediateValues;
import myitm.kim.recode.enums.WarningEnum;
import myitm.kim.ru.dto.ItmDto;
import myitm.kim.ru.mapper.ItmMapper;

import java.util.ArrayList;

public class Main {

    static String path = "E:\\work\\test\\2025\\12\\16\\map\\out.tif";

    static String path2 = "E:\\work\\test\\2025\\12\\16\\map\\1.jpg";

    static String path3 = "E:\\work\\test\\2025\\12\\16\\map\\111.tif";

    public static void main(String[] args) throws IOException {
        System.out.println("startMethod");

        /*
        HeightProfileCalculator heightProfileCalculator = new HeightProfileCalculator(50, 15, 20, 25, 5);
        heightProfileCalculator.calculateProfile(path3, 50, 15, 20, 25, 5);
        heightProfileCalculator.generateRandomCoordinates();
        */


        HeightProfileCalculator heightProfileCalculator = new HeightProfileCalculator();

        ArrayList<Double> heightsList = heightProfileCalculator.calculateRandomProfile(
                812,913,216,619,1149);
//        1,100, 100, 500, 500);
//        1,778, 1093, 615, 440);
//        151,1049, 651, 825, 890);


        System.out.println("preEndMethod");


        double[] heightArray = ItmMapper.getItmArray(heightsList, ItmMapper.getStepInMetr(heightProfileCalculator.getStep()));
        double[] pfl = heightArray;


        ItmDto itmDto = new ItmDto(pfl);

        ItmP2P itmP2P = new ItmP2P();
        int result = itmP2P.ITM_P2P_TLS_Ex(
                itmDto.getSearchItmDto().getH_tx__meter(), itmDto.getSearchItmDto().getH_rx__meter(),
                itmDto.getSearchItmDto().getPfl(),
                itmDto.getSearchItmDto().getClimate(), itmDto.getSearchItmDto().getN_0(),
                itmDto.getSearchItmDto().getF__mhz(), itmDto.getSearchItmDto().getPol(),
                itmDto.getSearchItmDto().getEpsilon(), itmDto.getSearchItmDto().getSigma(),
                itmDto.getSearchItmDto().getMdvar(),
                itmDto.getSearchItmDto().getTime(), itmDto.getSearchItmDto().getLocation(),
                itmDto.getSearchItmDto().getSituation(),
                itmDto.getSearchItmDto().getA__db(), itmDto.getSearchItmDto().getWarnings(),
                itmDto.getSearchItmDto().getIntermediateValues());

        double transmissionLoss = itmP2P.getA__db();
        WarningEnum warningEnum = itmP2P.getWarningEnum();

        itmDto.setResult(transmissionLoss, result, warningEnum);


        String transmissionLossString = Double.isNaN(itmDto.getTransmissionLoss()) ? "NaN" : String.valueOf(itmDto.getTransmissionLoss());

        System.out.println("endMethod");
    }
}