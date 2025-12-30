package constructor;

public class constructorTwo {
    public static class Employee {
        int empId;
        String name;
        double salary;

        Employee() {
            this.empId = 0;
            this.name = "Not Assigned";
            this.salary = 0.0;
        }

        Employee(int empId, String name) {
            this.empId = empId;
            this.name = name;
        }

        Employee(int empId, String name, double salary) {
            this(empId, name);
            this.salary = salary;

        }

        Employee(Employee e) {
            this.empId = e.empId;
            this.name = e.name;
            this.salary = e.salary;
        }

        void display() {
            System.out.println("Employee ID: " + this.empId);
            System.out.println("Employee name: " + this.name);
            System.out.println("Employee salary: " + this.salary);
        }
    }

    public static void main(String[] args) {
        Employee e = new Employee();
        e.display();
        System.out.println();
        Employee first = new Employee(101, "Raj Sharma", 75000.00);
        Employee second = new Employee(102, "Rahul Mishra", 85000.00);
        first.display();
        System.out.println();
        second.display();
    }
}
