import java.util.Scanner;

public class ExceptionHandling {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter a number: ");
            int num = sc.nextInt();

            System.out.println("Number = " + num);

        } catch (Exception e) {

            System.out.println("Invalid input!");
        }
    }
}