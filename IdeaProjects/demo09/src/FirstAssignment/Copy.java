package FirstAssignment;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class Copy {
    static void main(String[] args) throws Exception {
        FileInputStream fis = new FileInputStream("source.txt");
        FileOutputStream fos = new FileOutputStream("destination.txt");

        int byteData;
        int bytesCopied = 0;

        while ((byteData = fis.read()) != -1) {
            System.out.print((char)byteData);
            fos.write(byteData);
            bytesCopied++;
        }
        System.out.println("\nFile copied successfully.");
        System.out.println("Total bytes copied: " + bytesCopied);
    }
}
