package semester1.practice14.homework;

import java.util.*;

public class LosSantosGarage<K, T extends Vehicle>{
    private final LinkedHashMap<K, T> vehiclesByPlate = new LinkedHashMap<>();
    private final EnumMap<District, ArrayList<K>> districtSafehouses = new EnumMap<>(District.class);
    public LosSantosGarage() {
        for (District district : District.values()) {
            districtSafehouses.put(district, new ArrayList<>());
        }
    }
    public void parkVehicle(K plateKey, T vehicle, District district){
        if (plateKey == null || vehicle == null || district == null){
            return;
        }
        for (District d : District.values()){
            districtSafehouses.get(d).remove(plateKey);
        }
        vehiclesByPlate.put(plateKey, vehicle);
        if (!districtSafehouses.get(district).contains(plateKey)){
            districtSafehouses.get(district).add(plateKey);
        }
    }
    public T findByPlate(K plateKey){
        if (plateKey == null){
            return null;
        }
        return vehiclesByPlate.get(plateKey);
    }
    public boolean upgradeSportsCarTurbo(K plateKey, int extraSpeed){
        if (plateKey == null || extraSpeed <= 0){
            return false;
        }
        T vehicle = vehiclesByPlate.get(plateKey);
        if (vehicle instanceof SportsCar sc){
            sc.installTurboUpgrade(extraSpeed);
            return true;
        }
        return false;
    }
    public TreeMap<Integer, String> getTopSpeedRanking(){
        TreeMap<Integer, String> ranking = new TreeMap<>(Collections.reverseOrder());
        for (Map.Entry<K, T> entry : vehiclesByPlate.entrySet()){
            T v = entry.getValue();
            ranking.put(v.getEffectiveTopSpeed(),v.getLicensePlate() + " (" + v.getModel() + ")");
        }
        return ranking;
    }
    public int confiscateDestroyedOrWanted(){
        Iterator<Map.Entry<K, T>> it = vehiclesByPlate.entrySet().iterator();
        int removedCount = 0;
        while(it.hasNext()){
            Map.Entry<K, T> entry = it.next();
            T v = entry.getValue();
            if (v.getDurability() == 0 || v.isWanted()){
                it.remove();
                K plateKey = entry.getKey();
                for (District d : District.values()) {
                    List<K> list = districtSafehouses.get(d);
                    if (list != null) {
                        list.remove(plateKey);
                    }
                }
                removedCount++;
            }
        }
        return removedCount;
    }
    public double calculateTotalFleetValue(){
        double total = 0.0;
        for (T v : vehiclesByPlate.values()){
            total += v.calculateMarketValue();
        }
        return total;
    }
    public Map<K, T> getVehiclesSnapshot(){
        return new LinkedHashMap<>(vehiclesByPlate);
    }

}
