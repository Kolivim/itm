package myitm.kim.recode;

import java.util.Arrays;

public class IntermediateValues {

    double[] theta_hzn = new double[2];         //  theta_hzn[2];               // Terminal horizon angles

    double[] d_hzn__meter = new double[2];      //  d_hzn__meter[2];            // Terminal horizon distances, in meters

    double[] h_e__meter = new double[2];        //  h_e__meter[2];              // Terminal effective heights, in meters

    double N_s;                 // Surface refractivity, in N-Units

    double delta_h__meter;      // Terrain irregularity parameter, in meters

    double A_ref__db;           // Reference attenuation, in dB

    double A_fs__db;            // Free space basic transmission loss, in dB

    double d__km;               // Path distance, in km

    int mode;                   // Mode of propagation value


    public IntermediateValues() {}

    public IntermediateValues(double[] theta_hzn, double[] d_hzn__meter, double[] h_e__meter, double n_s, double delta_h__meter, double a_ref__db, double a_fs__db, double d__km, int mode) {
        this.theta_hzn = theta_hzn;
        this.d_hzn__meter = d_hzn__meter;
        this.h_e__meter = h_e__meter;
        N_s = n_s;
        this.delta_h__meter = delta_h__meter;
        A_ref__db = a_ref__db;
        A_fs__db = a_fs__db;
        this.d__km = d__km;
        this.mode = mode;
    }


    public double[] getTheta_hzn() {
        return theta_hzn;
    }

    public void setTheta_hzn(double[] theta_hzn) {
        this.theta_hzn = theta_hzn;
    }

    public double[] getD_hzn__meter() {return d_hzn__meter;}

    public void setD_hzn__meter(double[] d_hzn__meter) {
        this.d_hzn__meter = d_hzn__meter;
    }

    public double[] getH_e__meter() {
        return h_e__meter;
    }

    public void setH_e__meter(double[] h_e__meter) {
        this.h_e__meter = h_e__meter;
    }

    public double getN_s() {
        return N_s;
    }

    public void setN_s(double n_s) {
        N_s = n_s;
    }

    public double getDelta_h__meter() {
        return delta_h__meter;
    }

    public void setDelta_h__meter(double delta_h__meter) {
        this.delta_h__meter = delta_h__meter;
    }

    public double getA_ref__db() {
        return A_ref__db;
    }

    public void setA_ref__db(double a_ref__db) {
        A_ref__db = a_ref__db;
    }

    public double getA_fs__db() {
        return A_fs__db;
    }

    public void setA_fs__db(double a_fs__db) {
        A_fs__db = a_fs__db;
    }

    public double getD__km() {
        return d__km;
    }

    public void setD__km(double d__km) {
        this.d__km = d__km;
    }

    public int getMode() {
        return mode;
    }

    public void setMode(int mode) {
        this.mode = mode;
    }


    @Override
    public String toString() {
        return "IntermediateValues{" +
                "theta_hzn=" + Arrays.toString(theta_hzn) +
                ", d_hzn__meter=" + Arrays.toString(d_hzn__meter) +
                ", h_e__meter=" + Arrays.toString(h_e__meter) +
                ", N_s=" + N_s +
                ", delta_h__meter=" + delta_h__meter +
                ", A_ref__db=" + A_ref__db +
                ", A_fs__db=" + A_fs__db +
                ", d__km=" + d__km +
                ", mode=" + mode +
                '}';
    }


}
