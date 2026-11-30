public class StdRecord {

    int id;
    String name;
    int marks;

    StdRecord(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println(
                "ID: " + id +
                        ", Name: " + name +
                        ", Marks: " + marks
        );
    }

    public static void main(String[] args) {

        StdRecord s1 =
                new StdRecord(1, "Amruta", 85);

        StdRecord s2 =
                new StdRecord(2, "Rahul", 78);

        s1.display();
        s2.display();
    }
}