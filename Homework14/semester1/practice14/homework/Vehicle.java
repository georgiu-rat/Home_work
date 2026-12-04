package semester1.practice14.homework;

public abstract class Vehicle {
    final String licensePlate;
    final String model;
    final double basePrice;
    final int topSpeed;
    int durability;
    boolean wanted;
    Vehicle(String licensePlate,String model,double basePrice,int topSpeed,int durability,boolean wanted){
        this.licensePlate=licensePlate;
        this.model=model;
        this.basePrice=basePrice;
        this.topSpeed=topSpeed;
        this.durability=durability;
        this.wanted=wanted;
    }
    public int getTopSpeed() {
        return topSpeed;
    }
    public double getBasePrice() {
        return basePrice;
    }
    public String getLicensePlate() {
        return licensePlate;
    }
    public String getModel() {
        return model;
    }
    public int getDurability() {
        return durability;
    }
    public boolean isWanted() {
        return wanted;
    }
    public abstract String getVehicleClass();
    public abstract int getEffectiveTopSpeed();
    public abstract double calculateMarketValue();
    @Override
    public String toString(){
        return "\n\n[" + getVehicleClass() + "] " + licensePlate + " - " + model + "\n | швидкість: " + getEffectiveTopSpeed() + " км/год"
                + "\n | міцність: " + durability + "\n | розшук: " + wanted + "\n | ціна: " + calculateMarketValue();
    }
}
