
public class OopsConcept{

    // Properties
    int rollNo;
    String name;
    int marks;

    // Method
    void displayDetails() {
        System.out.println("Student Details");
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {

        // Creating object
        OopsConcept s1 = new OopsConcept();

        // Assigning values
        s1.rollNo = 101;
        s1.name = "Amruta";
        s1.marks = 85;

        // Calling method
        s1.displayDetails();
    }
}
