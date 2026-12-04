package semester1.practice14.homework;
enum District { VINEWOOD, DOWNTOWN, DEL_PERRO, GROVE_STREET }
public class Task5GtaGarageAndHeistHub {
    public static void main(String[] args){
        LosSantosGarage<String, Vehicle> hub = new LosSantosGarage<>();
        hub.parkVehicle("LS-001", new SportsCar(15, "LS-001", "Pfister Comet SR", 1_145_000.0, 290, 95, false), District.VINEWOOD);
        hub.parkVehicle("LS-002", new ArmoredVehicle(4, "LS-002", "Karin Kuruma (Armored)", 698_000.0, 235, 100, false), District.DOWNTOWN);
        hub.parkVehicle("LS-003", new SportsCar(20, "LS-003", "Pegassi Zentorno", 725_000.0, 310, 0, false), District.DEL_PERRO);
        hub.parkVehicle("LS-004", new ArmoredVehicle(5, "LS-004", "HVY Insurgent Pick-Up", 1_795_000.0, 210, 88, true), District.GROVE_STREET);
        hub.parkVehicle("LS-005", new SportsCar(10, "LS-005", "Grotti Itali GTO", 1_965_000.0, 318, 100, false), District.VINEWOOD);
        System.out.println("турбо апгрейд "+hub.upgradeSportsCarTurbo("LS-001",35));
        System.out.println("список "+hub.getTopSpeedRanking());
        System.out.println("конфіскованих машин " +hub.confiscateDestroyedOrWanted());
        System.out.println("ціна "+hub.calculateTotalFleetValue());
        System.out.println(""+hub.getVehiclesSnapshot());
        System.out.println();
    }
}
