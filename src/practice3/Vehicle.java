package practice3;

public abstract  class Vehicle {
    protected String vehicleNumber;
    protected String manufacturer;
    protected int year;
    protected String color;
    protected Owner owner;

    public Vehicle(
            String vehicleNumber,
            String manufacturer,
            int year,
            String color,
            Owner owner) {

        if(vehicleNumber.length() != 5) {
            throw new IllegalArgumentException(
                    "Vehicle number must have 5 chars");
        }

        if(!(manufacturer.equals("Honda")
                || manufacturer.equals("Yamaha")
                || manufacturer.equals("Toyota")
                || manufacturer.equals("Suzuki"))) {

            throw new IllegalArgumentException(
                    "Invalid manufacturer");
        }

        int currentYear = java.time.Year.now().getValue();

        if(year <= 2000 || year > currentYear) {

            throw new IllegalArgumentException("Invalid year");
        }

        this.vehicleNumber = vehicleNumber;

        this.manufacturer = manufacturer;

        this.year = year;

        this.color = color;

        this.owner = owner;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public Owner getOwner() {
        return owner;
    }

    @Override
    public String toString() {
        return vehicleNumber
                + " - "
                + manufacturer
                + " - "
                + year
                + " - Owner: "
                + owner;
    }
}
