package polymorphism;

class Animal {
    String name;

    void makeSound() {
        System.out.println("Some generic sound");
    }

    void eat(String food) {
        System.out.println("Animal is eating : " + food);
    }

    void eat(String food, int quantity) {
        System.out.println("Animal is eating " + quantity + " units of " + food);
    }

    void sleep(int hours) {
        System.out.println("Animal is sleeping" + hours);
    }
}

class Dog extends Animal {
    void makeSound() {
        System.out.println("Dog is  " + this.name + " and barking");
    }

    void sleep(int hour) {
        System.out.println("Dog sleeping for : " + hour + " hour");
    }
}

class Cat extends Animal {
    void makeSound() {
        System.out.println("cat is " + this.name + " called meow");
    }

    void sleep(int h) {
        System.out.println("cat sleeping for : " + h + " hour");
    }
}

public class polymorphismOne {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.name = "Kalu";
        a.eat("meat", 500);
        a.makeSound();
        a.sleep(2);
        System.out.println();
        Animal b = new Cat();
        b.name = "Rozi";
        b.eat("milk", 250);
        b.makeSound();
        b.sleep(6);

    }
}
