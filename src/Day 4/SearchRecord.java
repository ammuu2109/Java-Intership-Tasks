import java.util.ArrayList;
import java.util.Scanner;

public class SearchRecord {

    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Amruta");
        students.add("Rahul");
        students.add("Sneha");
        students.add("Priya");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name to search: ");
        String name = sc.nextLine();

        if (students.contains(name)) {
            System.out.println("Student found: " + name);
        } else {
            System.out.println("Student not found");
        }
    }
}