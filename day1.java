//Check if a number is Positive, Negative, or Zero
import java.util.Scanner;

public class day1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n > 0)
            System.out.println("The number is Positive.");
        else if (n < 0)
            System.out.println("The number is Negative.");
        else
            System.out.println("The number is Zero.");
    }
}

