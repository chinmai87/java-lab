class Vehicl {

    private String brand;
    protected int speed;
    String fuelType;

    Vehicl() {
        brand = "suzuki";
        speed = 110;
        fuelType = "Petrol";
    }

    Vehicl(String brand, int speed, String fuelType) {
        this.brand = brand;
        this.speed = speed;
        this.fuelType = fuelType;
    }

    public void setDetails(String brand, int speed, String fuelType) {
        this.brand = brand;
        this.speed = speed;
        this.fuelType = fuelType;
    }

    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Fuel Type: " + fuelType);
    }

    public static void main(String[] args) {

        Vehicl v1 = new Vehicl();
        v1.displayDetails();

        System.out.println();
        Vehicl v2 = new Vehicl("Honda", 120, "Diesel");
        v2.displayDetails();

        System.out.println();

        v1.setDetails("Toyota", 100, "Petrol");
        v1.displayDetails();
    }
}