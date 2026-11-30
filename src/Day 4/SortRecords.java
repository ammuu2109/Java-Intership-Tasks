import java.util.ArrayList;
import java.util.Collections;

public class SortRecords {

    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Rahul");
        students.add("Amruta");
        students.add("Sneha");
        students.add("Priya");

        System.out.println("Before Sorting:");
        System.out.println(students);

        Collections.sort(students);

        System.out.println("After Sorting:");
        System.out.println(students);
    }
}