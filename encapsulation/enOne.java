package encapsulation;

class Employee {
    private int id;
    protected String name;
    String department;
    public double salary;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;

    }

    private void generateId() {
        System.out.println("Generating ID...");
    }

    protected void displayName() {
        System.out.println("Name: " + name);
    }

    void displayDept() {
        System.out.println("Department: " + department);
    }

    public void setId(int id) {
        this.id = id;
    }

    void callId() {
        generateId();
    }

    void displayId() {
        System.out.println("ID: " + id);
    }

    protected int getID() {
        return id;
    }
}

public class enOne {
    public static void main(String[] args) {
        Employee e = new Employee(101, "Rakesh");
        e.displayName();
        e.department = "IT";
        e.displayDept();
        System.out.println();
        e.name = "hive";
        e.displayName();
        e.setId(110);
        e.callId();
        e.displayId();
        e.displayDept();
        System.out.println("ID: " + e.getID());

    }
}
