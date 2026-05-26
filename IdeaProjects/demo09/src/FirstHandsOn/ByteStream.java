package FirstHandsOn;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class ByteStream {
    public static void main(String[] args) throws Exception {

        FileInputStream fileInputStream = new FileInputStream("input.txt");
        FileOutputStream fileOutputStream = new FileOutputStream("output.txt");

        int read;
        while ((read = fileInputStream.read()) != -1) {
            System.out.print((char)read);
            fileOutputStream.write(read);
        }

        fileInputStream.close();
        fileOutputStream.close();

        System.out.println("\nFile copied successfully");
    }
}
