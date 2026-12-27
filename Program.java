import java.util.Scanner;

public class PassFail {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks (0-100): ");
        int marks = sc.nextInt();

        if (marks >= 40 && marks <= 100) {
            System.out.println("Result: Passed");
        } else if (marks >= 0 && marks < 40) {
            System.out.println("Result: Failed");
        } else {
            System.out.println("Invalid marks!");
        }
        sc.close();
    }
}
