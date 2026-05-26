package Assignments;

public class NumAsStrings {
    static void main(String[] args) {
        String input = "45";

        try {
            Integer intObj = Integer.parseInt(input);
            Double doubleObj = Double.valueOf(input);
            Float floatObj = Float.valueOf(input);

            System.out.println("additon " + (intObj + doubleObj));
            System.out.println("multiplication " + (floatObj * doubleObj));

        } catch (NumberFormatException e) {
            System.out.println("Error: The input '" + input + "' is not a valid numeric value for these types.");
        } finally {
            System.out.println("Operation performed succsesfully!!!!");
        }
    }
}
