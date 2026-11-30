import java.util.ArrayList;

public class ArrayListExample {

    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Amruta");
        students.add("Rahul");
        students.add("Sneha");

        System.out.println("Student List:");

        for (String name : students) {
            System.out.println(name);
        }
    }
}