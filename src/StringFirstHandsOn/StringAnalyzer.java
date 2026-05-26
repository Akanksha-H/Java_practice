package StringFirstHandsOn;

public class StringAnalyzer {
     String text;

    StringAnalyzer(String text){
         this.text = text;
        System.out.println("Input text is " + text);
     }

     public void countTotalCharacters(){
         int count = 0;
         char [] charsInString = text.toCharArray();
         for (int i = 0; i < charsInString.length; i++) {
             count++;
         }
         System.out.println("Total characters are = " + count);
     }

     public void countVovelsAndConsonents(){
         int vovelCount = 0;
         int consonetCount = 0;
         char [] charsInString = text.toCharArray();
         for (int i = 0; i < charsInString.length; i++) {
             char ch = charsInString[i];

             if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
                     ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
                 vovelCount++;
             } else
                consonetCount++;
         }
         System.out.println("Total Vowels in string are: " + vovelCount);
         System.out.println("Total Consonets in string are: " + consonetCount);
     }

     public void countDigits(){
         int digitCount = 0;
         char [] charsInString = text.toCharArray();
         for (int i = 0; i < charsInString.length; i++) {
             char ch = charsInString[i];
             if (ch >= '0' && ch <= '9') {
                 digitCount++;
             }
         }
         System.out.println("Total digits in string are: " + digitCount);
     }

    public void countSpaces(){
        int spaceCount = 0;
        char [] charsInString = text.toCharArray();
        for (int i = 0; i < charsInString.length; i++) {
            char ch = charsInString[i];
            if (ch == ' ') {
                spaceCount++;
            }
        }
        System.out.println("Total spaces in string are: " + spaceCount);
    }

    static void main(String[] args) {
        StringAnalyzer stringAnalyzer = new StringAnalyzer("AAkanksha");
        stringAnalyzer.countTotalCharacters();
        stringAnalyzer.countVovelsAndConsonents();

        StringAnalyzer stringAnalyzer2 = new StringAnalyzer("AAkanksha45121");
        stringAnalyzer2.countDigits();

        StringAnalyzer stringAnalyzer3 = new StringAnalyzer("AAkanksha      555");
        stringAnalyzer3.countDigits();
        stringAnalyzer3.countSpaces();

    }
}
