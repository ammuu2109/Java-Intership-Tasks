class Student {
    String name = "Amruta";
    int rollNo = 10;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
    }
}

public class StudentClass{
    public static void main(String[] args) {
        Student s = new Student();
        s.display();
    }
}