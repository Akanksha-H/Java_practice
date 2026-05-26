package SecondHandsON;

import java.util.Scanner;

public class WordAnalyzer {

    static void analyzeWord(String word){
        try {
            System.out.println("Word length is " + word.length());
            System.out.println("First word is " + word.charAt(0));
            System.out.println("Sub string from index 2 is " + word.substring(2));
            System.out.println("Converted to lower case " + word.toLowerCase());
        } catch(StringIndexOutOfBoundsException e){
            System.out.println("String is out of bounds");
        } catch(NullPointerException e){
            System.out.println("THe string is null");
        } catch(Exception e){
            System.out.println("THere is some error");
        }
    }

    static void main(String[] args) {

       //analyzeWord(null); //for NullPointerException
      // analyzeWord("IS");// for StringIndexOutOfBoundsException
        analyzeWord("PROGRAMMING");

    }
}
