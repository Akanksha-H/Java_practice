package FourthHandsOn;

public class TextEditor {
    void editText(String sentence){
        StringBuffer stringBuffer = new StringBuffer(sentence);

        int start = stringBuffer.indexOf("powerful");
        int end = start + "powerful".length();
        stringBuffer.replace(start, end, "awesome");
        System.out.println("Replace Output: " + stringBuffer);

        stringBuffer.delete(4, 7);
        System.out.println("After Delete: " + stringBuffer);

//        TO TET StringIndexOutOfBoundsException
//        stringBuffer.delete(11, 47);
//        System.out.println("After Delete: " + stringBuffer);

        stringBuffer.reverse();
        System.out.println("Reverse Output: " + stringBuffer);

    }

    static void main(String[] args) {
        TextEditor editor = new TextEditor();

        try {
            //editor.editText(null); //TO test null
            editor.editText("Java is powerful");

        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Error: Index is out of range.");
        } catch (NullPointerException e) {
            System.out.println("Error: Input string cannot be null.");
        } catch (Exception e) {
            System.out.println("Error: An unexpected error occurred.");
        }
    }
}



