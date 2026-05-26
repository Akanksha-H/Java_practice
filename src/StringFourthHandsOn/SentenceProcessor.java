package StringFourthHandsOn;

public class SentenceProcessor {
    public String string;

    SentenceProcessor(String string){
        this.string = string;
    }

    public void longestWord() {
        int count = 0;
        char[] charsInString = string.toCharArray();

        System.out.println("Given input is " + string);
        String longestWord = "";
        String currentWord = "";

        for (int i = 0; i < charsInString.length; i++) {
            count++;
            char c = charsInString[i];
            if (c != ' ') {
                currentWord += c;
            }
            if (c == ' ' || i == charsInString.length - 1) {
                if (currentWord.length() > longestWord.length()) {
                    longestWord = currentWord;
                }
                currentWord = "";
            }
        }
        System.out.println("Total characters are = " + count);
        System.out.println("The longest word in input is: " + longestWord);
        System.out.println("Length of longest word is " + longestWord.length());
    }

    static void main(String[] args) {
    SentenceProcessor sentenceProcessor = new SentenceProcessor("Java programming language is powerful");
    sentenceProcessor.longestWord();
    }
}
