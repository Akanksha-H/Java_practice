package Practice;

import java.util.Objects;
import java.util.Scanner;

public class InvalidInputException extends Exception {

    public InvalidInputException(String message) {
        super(message);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String username = "Java001";
        String password = "Java002";

        try {
            System.out.println("Enter username");
            String username1 = scanner.nextLine();
            if (!Objects.equals(username1, username)) {
                throw new InvalidInputException("Username invalid. Try again!!!!");
            }

            System.out.println("Username matched");

            System.out.println("Enter password");
            String password1 = scanner.nextLine();

            if (!Objects.equals(password1, password)) {
                throw new InvalidInputException("Password invalid. Try again!!");
            }
            System.out.println("Password matched");
        } catch (InvalidInputException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Execution finished.");
        }
    }
}
