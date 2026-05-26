package StringThirdHandsOn;

public class StringComparator {
    public static boolean isEqual(String s1, String s2) {
        System.out.println("Two given strings are " + s1 + " and " + s2);

        if (s1.length() != s2.length()) {
            System.out.println("False : Strings does not contain the same amount of characters");
            return false;
        } else
            System.out.println("True : Strings does contain the same amount of characters");

        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                System.out.println("False : Strings do not contain the same characters in the same order");
                return false;
            }
        }
        System.out.println("True : Strings contain the same characters in the same order");
        return true;
    }

    public static void main(String[] args) {
        isEqual("Astha", "Asthik");
        System.out.println("-------------------------");

        isEqual("Apple", "Apply");
        System.out.println("-------------------------");

        isEqual("Hello", "Hello");
        System.out.println("-------------------------");
    }
}

