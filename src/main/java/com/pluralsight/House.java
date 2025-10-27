package com.pluralsight;

public class House extends Asset {
    private String address;
    private int condition;
    private int squareFoot;
    private int lotSize;


    public House(String description, String dateAcquired, double originalCost, String address, int condition, int squareFoot, int lotSize) {
        super(description, dateAcquired, originalCost);
        this.address = address;
        this.condition = condition;
        this.squareFoot = squareFoot;
        this.lotSize = lotSize;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getCondition() {
        return condition;
    }

    public void setCondition(int condition) {
        this.condition = condition;
    }

    public int getSquareFoot() {
        return squareFoot;
    }

    public void setSquareFoot(int squareFoot) {
        this.squareFoot = squareFoot;
    }

    public int getLotSize() {
        return lotSize;
    }

    public void setLotSize(int lotSize) {
        this.lotSize = lotSize;
    }


    public double getValue(){
        double value = 0;
        switch(condition){
            case 1:
                value = 180 * getSquareFoot() + (0.25 * getLotSize());
                break;
            case 2:
                value = 130 * getSquareFoot() + (0.25 * getLotSize());
                break;
            case 3:
                value = 90 * getSquareFoot() + (0.25 * getLotSize());
                break;
            case 4:
                value = 80 * getSquareFoot() + (0.25 * getLotSize());
                break;
            default:
                System.out.println("Error");
        }
        return value;
    }

    @Override
    public String toString() {
        return super.toString()+ "\n---" + "\nHouse Info" +
                "\nAddress: " + address +
                "\nCondition: " + condition +
                "\nSquare Foot: " + squareFoot +
                "\nLot Size: " + lotSize;
    }
}
