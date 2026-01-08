package myitm.kim.ru.dto;

import myitm.kim.recode.IntermediateValues;
import myitm.kim.recode.enums.WarningEnum;

public class ItmDto {

    /** Basic transmission loss, in dB */
    private double transmissionLoss;

    private int result;

    private WarningEnum warningEnum;

    private SearchItmDto searchItmDto = new SearchItmDto();


    public ItmDto() {}


    public ItmDto(double[] pfl) {
        this.searchItmDto.setPfl(pfl);
    }


    public ItmDto(double transmissionLoss, int result, WarningEnum warningEnum, IntermediateValues intermediateValues) {
        this.transmissionLoss = transmissionLoss;
        this.result = result;
        this.warningEnum = warningEnum;
        this.searchItmDto.setIntermediateValues(intermediateValues);
    }


    public ItmDto(double transmissionLoss, int result, WarningEnum warningEnum, IntermediateValues intermediateValues , double[] pfl) {
        this.transmissionLoss = transmissionLoss;
        this.result = result;
        this.warningEnum = warningEnum;
        this.searchItmDto.setIntermediateValues(intermediateValues);
        this.searchItmDto.setPfl(pfl);
    }


    public void setResult(double transmissionLoss, int result, WarningEnum warningEnum) {
        this.transmissionLoss = transmissionLoss;
        this.result = result;
        this.warningEnum = warningEnum;
    }

    public double getTransmissionLoss() {return transmissionLoss;}
    public void setTransmissionLoss(double transmissionLoss) {this.transmissionLoss = transmissionLoss;}

    public int getResult() {return result;}
    public void setResult(int result) {this.result = result;}

    public WarningEnum getWarningEnum() {return warningEnum;}
    public void setWarningEnum(WarningEnum warningEnum) {this.warningEnum = warningEnum;}

    public SearchItmDto getSearchItmDto() {return searchItmDto;}
    public void setSearchItmDto(SearchItmDto searchItmDto) {this.searchItmDto = searchItmDto;}

    public IntermediateValues getIntermediateValues() {return this.searchItmDto.getIntermediateValues();}
    public void setIntermediateValues(IntermediateValues intermediateValues) {this.searchItmDto.setIntermediateValues(intermediateValues);}


    @Override
    public String toString() {
        return "ItmDto{" +
                "transmissionLoss=" + transmissionLoss +
                ", result=" + result +
                ", warningEnum=" + warningEnum +
                ", searchItmDto=" + searchItmDto +
                '}';
    }


}
