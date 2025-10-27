package com.pluralsight;

import java.time.LocalDate;

public class Vehicle extends Asset {
    private String makeModel;
    private int year;
    private int odometer;


    public Vehicle(String description, String dateAcquired, double originalCost, String makeModel, int year, int odometer) {
        super(description, dateAcquired, originalCost);
        this.makeModel = makeModel;
        this.year = year;
        this.odometer = odometer;
    }

    public String getMakeModel() {
        return makeModel;
    }

    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getOdometer() {
        return odometer;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }

    public double getValue(){
        double value;
        LocalDate today = LocalDate.now();
        int currentYear = today.getYear();
        int carAge = currentYear - year;

        if (carAge <= 3){
            value = getOriginalCost() - (getOriginalCost() * (.03 * carAge));
        }
        else if (carAge <= 6) {
            value = getOriginalCost() - (getOriginalCost() * (.06 * carAge));
        }
        else if (carAge <=10){
            value = getOriginalCost() - (getOriginalCost() * (.08 * carAge));
        } else {
            value = 1000;
        }

        if (getOdometer() > 100000) {
            if (!getMakeModel().contains("Honda") || !getMakeModel().contains("Toyota")) {
                value -= (value * .25);
            }
        }

        return value;
    }

    @Override
    public String toString() {
        return super.toString() + "\n---" + "\nVehicle Info" +
                "\nMake Model:" + makeModel +
                "\nYear: " + year +
                "\nOdometer: " + odometer;
    }
}
