package SecondAssignment;

import java.io.FileReader;
import java.io.FileWriter;

public class CharStream {
    static void main(String[] args) throws Exception {
        FileReader fileReader = new FileReader("input.txt");
        FileWriter fileWriter = new FileWriter("output.txt");

        int data;

        while ((data = fileReader.read()) != -1) {
            char upperChar = Character.toUpperCase((char) data);
            System.out.print(upperChar);
            fileWriter.write(upperChar);
        }

        fileReader.close();
        fileWriter.close();
    }
}
