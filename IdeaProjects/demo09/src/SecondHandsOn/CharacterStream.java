package SecondHandsOn;
import java.io.FileReader;
import java.io.FileWriter;

public class CharacterStream {
    public static void main(String[] args) throws Exception {
        FileReader fileReader = new FileReader("data.txt");
        FileWriter fileWriter = new FileWriter("copy.txt");

        int charCount = 0;
        int lineCount = 0;
        StringBuilder content = new StringBuilder();

        int read;
        while ((read = fileReader.read()) != -1) {
            charCount++;
            char ch = (char) read;

            content.append(ch);
            fileWriter.write(read);

            if (ch == '\n') {
                lineCount++;
            }
        }

        if (charCount > 0) {
            if (content.charAt(content.length() - 1) != '\n') {
                lineCount++;
            }
        }

        String fullText = content.toString().trim();
        int wordCount = (fullText.isEmpty()) ? 0 : fullText.split(" ").length;

        fileReader.close();
        fileWriter.close();

        System.out.println("Total number of characters : " + charCount);
        System.out.println("Total number of lines  : " + lineCount);
        System.out.println("Total number of words   : " + wordCount);
    }
}

