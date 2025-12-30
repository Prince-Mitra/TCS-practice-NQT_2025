package inheritence;

class vehicle {
    String name;
    int speed;

    void move() {
        System.out.println("Vehicle moving");
    }

    void refuel(int liters) {
        System.out.println("vehicle refueled with " + liters + " liters");
    }

    void refuel(int liters, String fuelType) {
        System.out.println("Vehicle refueled with " + liters + " liters of " + fuelType);
    }
}

class landVehicle extends vehicle {
    int wheel;

    void move() {
        System.out.println(
                "Land Vehicle " + this.name + " moving at speed " + this.speed + " km/h on " + wheel + " wheels");
    }
}

class car extends landVehicle {
    void horn() {
        System.out.println("car honks");
    }

    void horn(String style) {
        System.out.println("Car honks in " + style);
    }
}

class bike extends landVehicle {
    void horn() {
        System.out.println("Bike rings");
    }

    void horn(String style) {
        System.out.println("Bike rings in " + style);
    }
}

class watervehicle extends vehicle {
    int capacity;

    void move() {
        System.out.println(
                "water vehicle " + this.name + " sailing at speed " + this.speed + " km/h with capacity " + capacity);
    }

    void anchor(String anchoring) {
        System.out.println(this.name + " is anchoring " + anchoring);
    }
}

public class inheriOne {
    public static void main(String[] args) {
        vehicle[] v = new vehicle[3];
        v[0] = new car();
        v[0].name = "Fortuner";
        v[0].speed = 100;
        v[0].move();
        v[0].refuel(15, "petrol");
        System.out.println();
        v[1] = new bike();
        v[1].name = "Duke";
        v[1].speed = 80;
        v[1].move();
        v[1].refuel(10, "petrol");
        System.out.println();
        v[2] = new watervehicle();
        v[2].name = "Titanic";
        v[2].speed = 30;
        v[2].move();
        v[2].refuel(5000, "diesel");

    }
}
