package Practice;

import java.io.*;

public class Maths implements Serializable {
    int a;
    int b;

    Maths(int a, int b){
        this.a = a;
        this.b = b;
    }
}

class Main1{
    static void main(String[] args) throws Exception {
        Maths maths = new Maths(12,12);
        FileOutputStream fs=new FileOutputStream("maths.ser");
        ObjectOutputStream os=new ObjectOutputStream(fs);

        os.writeObject(maths);

        FileInputStream stream=new FileInputStream("maths.ser");
        ObjectInputStream objectInputStream=new ObjectInputStream(stream);

        Maths maths1 =(Maths)objectInputStream.readObject();

        System.out.println("Original class values");
        System.out.println(maths1.a);
        System.out.println(maths1.b);

        System.out.println("Add operation " + (maths1.a + maths1.b));
    }
}
