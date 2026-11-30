import java.util.HashMap;

public class HashMapExample {

    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Amruta");
        students.put(102, "Rahul");
        students.put(103, "Sneha");

        System.out.println("Student Records:");

        for (Integer id : students.keySet()) {
            System.out.println(
                    "ID: " + id +
                            ", Name: " + students.get(id)
            );
        }
    }
}