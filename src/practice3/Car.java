package practice3;

public class Car extends  Vehicle{
    private int seats;

    private String engineType;

    public Car(
            String vehicleNumber,
            String manufacturer,
            int year,
            String color,
            Owner owner,
            int seats,
            String engineType) {

        super(
                vehicleNumber,
                manufacturer,
                year,
                color,
                owner
        );

        this.seats = seats;

        this.engineType =
                engineType;
    }

    @Override
    public String toString() {

        return "Car - "
                + super.toString();
    }
}
