// ---------- Abstraction ----------
abstract class Vehicle {   // Abstract class (cannot be instantiated)
    private String brand;  // Encapsulation (private field)

    // Constructor
    public Vehicle(String brand) {
        this.brand = brand;
    }

    // Encapsulation (getter/setter)
    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    // Abstract method -> forces subclasses to implement
    abstract void startEngine();

    // Normal method (can be inherited or overridden)
    void stopEngine() {
        System.out.println(brand + " engine stopped.");
    }
}

// ---------- Inheritance + Polymorphism ----------
class Car extends Vehicle {
    private int seats;

    public Car(String brand, int seats) {
        super(brand);
        this.seats = seats;
    }

    public int getSeats() {
        return seats;
    }

    @Override
    void startEngine() {  // Polymorphism (method overriding)
        System.out.println(getBrand() + " car engine started with a key!");
    }
}

class Bike extends Vehicle {
    private boolean hasGear;

    public Bike(String brand, boolean hasGear) {
        super(brand);
        this.hasGear = hasGear;
    }

    public boolean hasGear() {
        return hasGear;
    }

    @Override
    void startEngine() {  // Polymorphism (method overriding)
        System.out.println(getBrand() + " bike engine started with a button!");
    }
}

// ---------- Main Demo ----------
public class Main {
    public static void main(String[] args) {
        // Encapsulation in action (private fields accessed via methods)
        Car car = new Car("Toyota", 4);
        Bike bike = new Bike("Yamaha", true);

        // Polymorphism: Parent reference -> Child object
        Vehicle v1 = car;
        Vehicle v2 = bike;

        v1.startEngine(); // Toyota car engine started with a key!
        v2.startEngine(); // Yamaha bike engine started with a button!

        v1.stopEngine();  // Toyota engine stopped.
        v2.stopEngine();  // Yamaha engine stopped.

        // Using encapsulated getter
        System.out.println(car.getBrand() + " has " + car.getSeats() + " seats.");
        System.out.println(bike.getBrand() + " has gear? " + bike.hasGear());
    }
}
