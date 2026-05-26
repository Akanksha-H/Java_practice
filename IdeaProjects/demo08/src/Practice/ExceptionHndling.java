package Practice;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionHndling {
    static void main(String[] args) {
        try {
            int [] arr = {1,2};
            System.out.println(arr[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("This is ArrayIndexOutOfBoundsException exception");
            System.out.println("------------------------------");
        }

        try {
            String s = "Java is programming language";
            String [] split = s.split(" ");
            System.out.println(split[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("This is ArrayIndexOutOfBoundsException exception");
            System.out.println("------------------------------");
        }

        try {
            int a = 10, b = 0, c = a/b;
        } catch (ArithmeticException e) {
            System.out.println("This is ArithmeticException");
            System.out.println("------------------------------");
        }

        try {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter value in digit");
            int input = scanner.nextInt();

        } catch (InputMismatchException e) {
            System.out.println("This is InputMismatchException exception");
            System.out.println("------------------------------");
        }

        try {
            String t = null;
            System.out.println(t.length());
        } catch (NullPointerException e) {
            System.out.println("This is NullPointerException exception");
            System.out.println("------------------------------");
        }

    }
}
