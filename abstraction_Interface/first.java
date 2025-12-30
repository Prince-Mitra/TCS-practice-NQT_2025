package abstraction_Interface;

abstract class vehicle {
    String brand;
    int speed;

    vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    abstract void start();

    void displayInfo() {
        System.out.println("Brand: " + brand + " speed " + speed);
    }

}

interface electric {
    void chargebattery();
}

class car extends vehicle implements electric {
    car(String brand, int speed) { // always in child class if parent class have constructor then always call it
                                   // first using super
        super(brand, speed);
    }

    void start() {
        System.out.println("Car is starting with key");
    }

    @Override
    public void chargebattery() {

        System.out.println("Car battery charging");
    }
}

class bike extends vehicle {
    bike(String brand, int speed) { // always in child class if parent class have constructor then always call it
                                    // first using super
        super(brand, speed);
    }

    void start() {
        System.out.println("Bike is starting with kick");
    }
}

public class first {
    public static void main(String[] args) {
        car c = new car("Tesla", 120);
        c.displayInfo();
        c.start();
        c.chargebattery();
    }
}
