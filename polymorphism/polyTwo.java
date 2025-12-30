package polymorphism;

class vehicle {
    String name;
    int speed;

    void move() {
        System.out.println("Vehicle is moving");
    }

    void refuel(int liters) {
        System.out.println("Vehicle refueled with " + liters + " liters");
    }

    void refuel(int liters, String fuelType) {
        System.out.println("vehicle refueled with: " + liters + " liters of " + fuelType);

    }

}

class car extends vehicle {
    void move() {
        System.out.println("car " + this.name + " is driving at speed " + this.speed + " km/h");
    }

    void horn() {
        System.out.println("Car honks");
    }

    void horn(String style) {
        System.out.println("Car honks: " + style);
    }
}

class bike extends vehicle {
    void move() {
        System.out.println("bike " + this.name + " is driving at speed " + this.speed + " km/h");
    }

    void horn() {
        System.out.println("Bike rings");
    }

    void horn(String style) {
        System.out.println("Bike rings: " + style);
    }
}

public class polyTwo {
    public static void main(String[] args) {
        vehicle[] first = new vehicle[2];
        first[0] = new car();
        first[1] = new bike();
        first[0].name = "Honda Civic";
        first[0].speed = 120;
        first[0].move();
        first[0].refuel(50);
        ((car) first[0]).horn("Beep Beep");
        System.out.println();
        first[1].name = "Yamaha R15";
        first[1].speed = 80;
        first[1].move();
        first[1].refuel(15, "Petrol");
        ((bike) first[1]).horn("Ring Ring");

    }
}
