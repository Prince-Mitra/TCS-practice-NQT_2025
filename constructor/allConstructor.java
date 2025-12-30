package constructor;
class Car{
    String brand;
    int speed;
    Car(){
        this.brand="Unknown";
        this.speed=0;
        System.out.println(brand+" speed is "+speed);
    }
    Car(String brand){
        this.brand=brand;
        this.speed=0;
    }
    Car(int speed,String brand){
        this(brand); //this() must be the first line because Java needs to complete constructor chaining and initialize the object before any other statements execute.
        this.speed=speed;  
    }
    Car(Car obj){
        this.brand=obj.brand;
        this.speed=obj.speed;
    }
    void show(){
        System.out.println("Car brand is: "+this.brand);
        System.out.println("Car speed "+this.speed);
    }
}

public class allConstructor {
   public static void main(String[] args) {
    Car maruti = new Car();
    maruti.show();
    Car suzuki = new Car(50,"Suzuki");
    suzuki.show(); 


   } 
}
