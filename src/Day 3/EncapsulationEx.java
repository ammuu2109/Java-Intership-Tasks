class Empinfo {
    private String name;
    private double salary;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }
}

public class EncapsulationEx {
    public static void main(String[] args) {
        Empinfo e = new Empinfo();

        e.setName("Rahul");
        e.setSalary(25000);

        System.out.println("Employee Name: " + e.getName());
        System.out.println("Salary: " + e.getSalary());
    }
}