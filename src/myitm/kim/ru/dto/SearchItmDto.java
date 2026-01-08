package myitm.kim.ru.dto;

import myitm.kim.recode.IntermediateValues;
import myitm.kim.recode.enums.WarningEnum;

import java.util.Arrays;

public class SearchItmDto {

    private double[] pfl = null;

    private IntermediateValues intermediateValues = new IntermediateValues();

    private WarningEnum warnings = null;

    private double A__db = 0;

    private double h_tx__meter = 15;

    private double h_rx__meter = 3;

    private int climate = 5;

    private double N_0 = 301;

    private double f__mhz = 3500;

    private int pol = 1;

    private double epsilon = 15;

    private double sigma = 0.005;

    private int mdvar = 1;

    private double time = 50;

    private double location = 50;

    private double situation = 50;


    public SearchItmDto() {}


    public SearchItmDto(double[] pfl, IntermediateValues intermediateValues, WarningEnum warnings, double a__db, double h_tx__meter, double h_rx__meter, int climate, double n_0, double f__mhz, int pol, double epsilon, double sigma, int mdvar, double time, double location, double situation) {
        this.pfl = pfl;
        this.intermediateValues = intermediateValues;
        this.warnings = warnings;
        this.A__db = a__db;
        this.h_tx__meter = h_tx__meter;
        this.h_rx__meter = h_rx__meter;
        this.climate = climate;
        this.N_0 = n_0;
        this.f__mhz = f__mhz;
        this.pol = pol;
        this.epsilon = epsilon;
        this.sigma = sigma;
        this.mdvar = mdvar;
        this.time = time;
        this.location = location;
        this.situation = situation;
    }


    public double[] getPfl() {return pfl;}
    public void setPfl(double[] pfl) {this.pfl = pfl;}

    public IntermediateValues getIntermediateValues() {return intermediateValues;}
    public void setIntermediateValues(IntermediateValues intermediateValues) {this.intermediateValues = intermediateValues;}

    public WarningEnum getWarnings() {return warnings;}
    public void setWarnings(WarningEnum warnings) {this.warnings = warnings;}

    public double getA__db() {return A__db;}
    public void setA__db(double a__db) {A__db = a__db;}

    public double getH_tx__meter() {return h_tx__meter;}
    public void setH_tx__meter(double h_tx__meter) {this.h_tx__meter = h_tx__meter;}

    public double getH_rx__meter() {return h_rx__meter;}
    public void setH_rx__meter(double h_rx__meter) {this.h_rx__meter = h_rx__meter;}

    public int getClimate() {return climate;}
    public void setClimate(int climate) {this.climate = climate;}

    public double getN_0() {return N_0;}
    public void setN_0(double n_0) {N_0 = n_0;}

    public double getF__mhz() {return f__mhz;}
    public void setF__mhz(double f__mhz) {this.f__mhz = f__mhz;}

    public int getPol() {return pol;}
    public void setPol(int pol) {this.pol = pol;}

    public double getEpsilon() {return epsilon;}
    public void setEpsilon(double epsilon) {this.epsilon = epsilon;}

    public double getSigma() {return sigma;}
    public void setSigma(double sigma) {this.sigma = sigma;}

    public int getMdvar() {return mdvar;}
    public void setMdvar(int mdvar) {this.mdvar = mdvar;}

    public double getTime() {return time;}
    public void setTime(double time) {this.time = time;}

    public double getLocation() {return location;}
    public void setLocation(double location) {this.location = location;}

    public double getSituation() {return situation;}
    public void setSituation(double situation) {this.situation = situation;}


    @Override
    public String toString() {
        return "SearchItmDto{" +
                "pfl=" + Arrays.toString(pfl) +
                ", intermediateValues=" + intermediateValues +
                ", warnings=" + warnings +
                ", A__db=" + A__db +
                ", h_tx__meter=" + h_tx__meter +
                ", h_rx__meter=" + h_rx__meter +
                ", climate=" + climate +
                ", N_0=" + N_0 +
                ", f__mhz=" + f__mhz +
                ", pol=" + pol +
                ", epsilon=" + epsilon +
                ", sigma=" + sigma +
                ", mdvar=" + mdvar +
                ", time=" + time +
                ", location=" + location +
                ", situation=" + situation +
                '}';
    }


}
