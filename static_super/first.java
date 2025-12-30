package static_super;

class person{
    static String country="India";
    String name;
    int age;
    person(String name,int age){
        this.name=name;
        this.age=age;
    }
    static{
        System.out.println("Person class loaded");
    }
    static void showCountry(){
        System.out.println("Country: "+country);
    }
}
class student extends person{
    String schoolName;
    student(String name, int age,String schoolName){
        super(name,age);
        this.schoolName=schoolName;
    }
    void display(){
        System.out.println("Name: "+name+" age: "+this.age+ " school name: "+schoolName);
        person.showCountry();
    }
    static class helper{
        void printMsg(){
            System.out.println("Helper class working ");
        }
    }
}
public class first {
    public static void main(String[] args) {
        student a = new student("Raj",22,"BHS"); // Person class loaded 1
        student b = new student("Rahul",20,"NHI");
        a.display(); // Name: Raj age: 22 school name: BHS 2
        person.showCountry();
        student.helper h = new student.helper();
        h.printMsg();
        b.display();
    }
}
/*
Person class loaded
Name: Raj age: 22 school name: BHS
Country: India
Country: India
Helper class working 
Name: Rahul age: 20 school name: NHI
Country: India
 */
