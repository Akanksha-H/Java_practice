package Assignments;

public class StringTest {
    static void main(String[] args) {
        String first = "First";
        String second = "Second";
        String third = "First";

        //Testing string pool
        System.out.println(first == second);
        System.out.println(first == third);

        System.out.println(first.equals(second));
        System.out.println(first.equals(third));//checks value

        //Testing heap memory
        String fourth = new String("Fourth");
        String fifth = new String("First");

        System.out.println(first == fifth);
        System.out.println(first.equals(fifth));//checks value
    }
}
