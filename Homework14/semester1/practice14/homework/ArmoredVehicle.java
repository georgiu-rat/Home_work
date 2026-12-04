package semester1.practice14.homework;

public class ArmoredVehicle extends Vehicle{
    private final int armorLevel;
    public ArmoredVehicle(int armorLevel,String licensePlate,String model,double basePrice,int topSpeed,int durability,boolean wanted){
        super(licensePlate, model, basePrice, topSpeed,durability,wanted);
        this.armorLevel=armorLevel;
    }
    public String getVehicleClass(){
        return "бронемашина";
    }
    public int getEffectiveTopSpeed(){
        return getTopSpeed();
    }
    public double calculateMarketValue() {
        return getBasePrice() + armorLevel * 45000.0;
    }

}
