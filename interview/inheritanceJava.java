package interview;
class Animal{
    
}

public class inheritanceJava {
    public static class Parent {
        String father;
        String mother;

        Parent(String father, String mother) {
            this.father = father;
            this.mother = mother;
        }

        void maledisplay() {
            System.out.println("Father name: " + father);
        }

        void femaledisplay() {
            System.out.println("Mother name: " + mother);
        }
    }

    public static class male extends Parent {
        String son = "Jishnu";

        male(String father, String mother) {
            super(father, mother);
        }

        void display() {
            System.out.println("My name is: " + son);
        }
    }

    public static class female extends Parent {
        String daughter = "Haripodo";

        female(String father, String mother) {
            super(father, mother);
        }

        void display() {
            System.out.println("My name is: " + daughter);
        }
    }

    public static void main(String[] args) {
        male m = new male("Biswajit", "Puja");
        female f = new female("Biswajit", "Puja");
        m.display();
        m.maledisplay();
        f.display();
        f.femaledisplay();
    }
}