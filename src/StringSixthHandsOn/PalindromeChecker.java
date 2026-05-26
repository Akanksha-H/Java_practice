package StringSixthHandsOn;

public class PalindromeChecker {
    String word;

    PalindromeChecker(String word){
        this.word = word;
    }
    boolean isPalindrome(){
        int length = word.length();
        System.out.println("Given word is =  " + word);
        for (int i = 0; i < length / 2; i++) {
            char startingChar = word.charAt(i);
            char endingChar = word.charAt(length - 1 - i);
            if (startingChar != endingChar) {
                System.out.println("Given word is not palindrom");
                return false;
            }
        }
        System.out.println("Given word is palindorm");
        return true;
    }

    static void main(String[] args) {
        PalindromeChecker palindromeChecker1 = new PalindromeChecker("eye");
        PalindromeChecker palindromeChecker2 = new PalindromeChecker("nose");
        PalindromeChecker palindromeChecker3 = new PalindromeChecker("nayan");
        PalindromeChecker palindromeChecker4 = new PalindromeChecker("summer");

        palindromeChecker1.isPalindrome();
        System.out.println();
        palindromeChecker2.isPalindrome();
        System.out.println();
        palindromeChecker3.isPalindrome();
        System.out.println();
        palindromeChecker4.isPalindrome();
        System.out.println();
    }
}
