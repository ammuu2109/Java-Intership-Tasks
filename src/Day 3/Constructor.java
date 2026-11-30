class stdinfo {
    String name;
    int rollNo;

    // Constructor
    stdinfo(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
    }
}

public class Constructor{
    public static void main(String[] args) {
        stdinfo s = new stdinfo("Amruta", 10);
        s.display();
    }
}