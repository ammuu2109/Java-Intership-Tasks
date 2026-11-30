class Person {
    String name;

    Person(String name) {
        this.name = name;
    }

    void displayName() {
        System.out.println("Name: " + name);
    }
}

class Students extends Person {
    int rollNo;

    Students(String name, int rollNo) {
        super(name);
        this.rollNo = rollNo;
    }

    void displayStudent() {
        System.out.println("Roll No: " + rollNo);
    }
}

class Employees extends Person {
    int employeeId;

    Employees(String name, int employeeId) {
        super(name);
        this.employeeId = employeeId;
    }

    void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
    }
}

public class Inheritance {
    public static void main(String[] args) {

        Students s = new Students("Amruta", 10);

        System.out.println("Student Details:");
        s.displayName();
        s.displayStudent();

        Employees e = new Employees("Rahul", 101);

        System.out.println("\nEmployee Details:");
        e.displayName();
        e.displayEmployee();
    }
}