package practice3;

public class Main {
    static void main(String[] args) {
        VehicleManager vm = new VehicleManager();

        Owner o1 = new Owner(
                        "123456789012",
                        "An",
                        "an@gmail.com"
                );
        Vehicle c1 = new Car(
                        "A1234",
                        "Toyota",
                        2022,
                        "Black",
                        o1,
                        5,
                        "Gasoline"
                );

        vm.addVehicle(c1);
        vm.statistics();

        System.out.println(
                vm.searchByNumber(
                        "A1234"));
    }
}
