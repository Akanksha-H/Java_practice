package Practice;

public class StringPractice {
    static void main(String[] args) {
        String first = "First";
        String second = "Second";
        String third = "First";


        //Testing string pool
        System.out.println(first == second);
        System.out.println(first == third);

        first = third;

        //testing heap memory
        String fourth = new String("Fourth");
        String fifth  = new String("Fourth");

        System.out.println(fourth == fifth);
        System.out.println(fourth.equals(fifth));
    }
}
