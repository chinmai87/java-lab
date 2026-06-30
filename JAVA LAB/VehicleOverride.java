class Vehicle {
    void start() {
        System.out.println("Vehicle is starting");
    }
}

class Car extends Vehicle {
    void start() {
        System.out.println("Car starts with key ignition");
    }
}

class Bike extends Vehicle {
    void start() {
        System.out.println("Bike starts with kick or button");
    }
}
public class VehicleOverride {
    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        v.start();

        Car c = new Car();
        c.start();

        Bike b = new Bike();
        b.start();
    }
}