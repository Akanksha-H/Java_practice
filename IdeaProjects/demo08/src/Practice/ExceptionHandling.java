package Practice;

import javax.management.InvalidAttributeValueException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionHandling {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            int [] arr = {90,90};
            System.out.println(arr[2]);

            String s = "Java";
            String [] split = s.split("");
            System.out.println(split[5]);

            int a = 10, b = 0, c = a/b;

            System.out.println("Enter value in digit");
            int input = scanner.nextInt();

            String t = null;
            System.out.println(t.length());

        } catch (ArrayIndexOutOfBoundsException e){
            System.out.println("This is ArrayIndexOutOfBoundsException exception");
        } catch (ArithmeticException e){
            System.out.println("This is ArithmeticException");
        } catch (InputMismatchException e){
            System.out.println("THis is InputMismatchException ");
        } catch (NullPointerException e){
            System.out.println("This is NullPointerException");
        }catch (Exception e) {
            System.out.println("This is final exception block");
        } finally {
            System.out.println("THis is finally block");
        }
    }
}
