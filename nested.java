
import java.util.Scanner;

public class nested{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your marks: ");
        int marks = sc.nextInt();

        if (marks >= 35) {

            if (marks >= 90) {
                System.out.println("Pass - Excellent");
            }
            else {
                System.out.println("Pass");
            }

        }
        else {
            System.out.println("Fail");
        }

        sc.close();
    }
}
