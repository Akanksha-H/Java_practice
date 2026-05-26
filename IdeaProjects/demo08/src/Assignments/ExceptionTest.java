package Assignments;

import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class ExceptionTest {

    public void divide() {
        int divide = 9 / 0;
    }

    static void main(String[] args) throws Exception {
        ExceptionTest exceptionTest = new ExceptionTest();
        try {
            exceptionTest.divide();
        } catch (ArithmeticException e) {
            System.out.println(e);
        } finally {
            System.out.println("At finally block!!!!");
        }


        try {
            FileWriter writer = new FileWriter("Text.txt");
        } catch (FileNotFoundException e){
            System.out.println(e);
        } finally {
            System.out.println("At finally block!!!!");
        }
    }
}
