package Assignments;
import java.util.Scanner;
public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // 1. Take String input
            System.out.print("Enter a string: ");
            String input = sc.nextLine();

            // 2. Reverse the string using StringBuilder
            StringBuilder sb = new StringBuilder(input);
            String reversed = sb.reverse().toString();
            System.out.println("Reversed String: " + reversed);

            // 3. Convert string length into a Wrapper class object
            Integer lengthObj = Integer.valueOf(input.length());
            System.out.println("String Length (Wrapper): " + lengthObj);

            // 4. Throw an exception manually if length is less than 5
            if (lengthObj < 5) {
                throw new Exception("Input too short! Minimum 5 characters required.");
            }
            System.out.println("Validation successful: String meets length requirements.");
        } catch (Exception e) {
            // 5. Handle the exception
            System.out.println("Caught Exception: " + e.getMessage());
        } finally {
            // Ensure finally block always executes
            System.out.println("Cleaning up... Finally block executed.");
            sc.close();
        }
    }
}
