package practice3;
import java.util.*;

public class VehicleManager {
    private ArrayList<Vehicle> list = new ArrayList<>();

    private HashSet<String> vehicleNumbers = new HashSet<>();

    private HashSet<String> cmndSet = new HashSet<>();

    public boolean addVehicle(Vehicle v) {
        if(vehicleNumbers.contains(v.getVehicleNumber())) {
            return false;
        }

        if(cmndSet.contains(v.getOwner().getCmnd())) {
            return false;
        }

        list.add(v);
        vehicleNumbers.add(v.getVehicleNumber());

        cmndSet.add(v.getOwner().getCmnd());
        return true;
    }

    public Vehicle searchByNumber(String number) {

        for(Vehicle v : list) {
            if(v.getVehicleNumber().equals(number)) {
                return v;
            }
        }

        return null;
    }

    public void searchByCMND(String cmnd) {
        for(Vehicle v : list) {
            if(v.getOwner().getCmnd().equals(cmnd)) {
                System.out.println(v);
            }
        }
    }

    public void deleteByManufacturer(String manufacturer) {
        list.removeIf(v -> v.getManufacturer().equals(manufacturer));
    }

    public void sortDescending() {
        list.sort((a, b) -> b.getVehicleNumber().compareTo(a.getVehicleNumber()));
    }

    public void statistics() {
        int cars = 0;
        int bikes = 0;
        int trucks = 0;
        for(Vehicle v : list) {
            if(v instanceof Car)
                cars++;
            else if(v instanceof Motorbike)
                bikes++;
            else if(v instanceof Truck)
                trucks++;
        }
        System.out.println("Cars: " + cars);
        System.out.println("Motorbikes: " + bikes);
        System.out.println("Trucks: " + trucks);
    }
}
