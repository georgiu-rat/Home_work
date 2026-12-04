package semester1.practice14.homework;

public class SportsCar extends Vehicle {
    private int turboBonus;
    public SportsCar(int turboBonus,String licensePlate,String model,double basePrice,int topSpeed,int durability,boolean wanted){
        super(licensePlate,model,basePrice,topSpeed,durability,wanted);
        this.turboBonus=turboBonus;

    }
    public void installTurboUpgrade(int extraSpeed){
        if (extraSpeed > 0){
            this.turboBonus += extraSpeed;
        }
    }
    public int getTurboBonus() {
        return turboBonus;
    }

    public String getVehicleClass(){
        return "спорткар";
    }
    public int getEffectiveTopSpeed(){
        return getTopSpeed() + turboBonus;
    }
    public double calculateMarketValue() {
        return getBasePrice() + turboBonus * 1500.0;
    }
}
