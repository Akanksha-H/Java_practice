package Practice;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//public static void processData() throws ArrayIndexOutOfBoundsException, ArithmeticException, NullPointerException {
//    int[] arr = {90, 90};
//    int index = 2;
//
//    if (index <= arr.length) {
//        throw new ArrayIndexOutOfBoundsException("Index out of range!");
//    }
//
//    System.out.println(arr[index]);
//
//    String t = null;
//
//    if (t == null){
//        throw new NullPointerException("The value is null");
//    }
//    System.out.println(t.length());
//}public class FileIO {
//    public static void main(String[] args)throws Exception{
//        //input stream
//        FileInputStream inputStream= new FileInputStream("t1.txt");
//        int a=inputStream.read();
//
//        while(a!=-1){
//            System.out.print((char) a);
//             a=inputStream.read();
//        }
//        //byte -outputstream
//        FileOutputStream outputStream=new FileOutputStream("t1.txt");
//        outputStream.write(65);
//        byte writearray[]={65,90,97,122,32,0,9};
//        outputStream.write(writearray);
//
//        while(a!=-1){
//            System.out.print((char) a);
//            a=inputStream.read();
//        }
//       //character - reader
//        FileReader reader=new FileReader("t2.txt");
//        a=reader.read();
//        while(a!=-1){
//            System.out.print((char) a);
//            a=reader.read();
//        } reader.close();
//        //character - write
//        FileWriter writer=new FileWriter("t2.txt");
//        writer.write("how are you?");
//        writer.close();
//
//    }
//}
//import java.io.FileInputStream;
//import java.io.FileNotFoundException;
//import java.io.FileOutputStream;
//import java.util.Arrays;
//
//public class Main {
//    public static void main(String[] args) throws Exception {
//
//
//
//        FileOutputStream outputStream=new FileOutputStream("data.txt",true);
//        System.out.println("Before Modifying");
//        show();
//        System.out.println();
//        byte arr[]=new byte[]{72,65,90,89,87,86,85,84,83,82,81,70,80};
//
//        outputStream.write(arr);
//
//        System.out.println("After Modifying");
//        show();
//    }
//
//    static void show() throws Exception{
//        FileInputStream inputStream=new FileInputStream("data.txt");
//
//        int c=inputStream.read();//72
//        while(c!=-1){
//            System.out.print((char)c);
//            c=inputStream.read();
//        }
//    }
//}
//import java.io.FileReader;
//import java.io.FileWriter;
//
//public class Practice.Main1 {
//    public static void main(String[] args) throws Exception{
//
//        FileWriter writer=new FileWriter("Text.txt");
//        writer.write(65);
//        writer.close();
//    }
//
//    static void show() throws Exception{
//        FileReader reader=new FileReader("Text.txt");
//        int c=reader.read();
//        while(c!=-1){
//            System.out.print((char)c);
//            c=reader.read();
//        }
//        reader.close();
//    }
//}
//import java.io.FileInputStream;
//import java.io.FileOutputStream;
//
//public class Imgesss {
//    public static void main(String[] args) throws Exception{
//        FileInputStream inputStream=new FileInputStream("process.png");
//        FileOutputStream outputStream=new FileOutputStream("copy.png");
//
//        int data=inputStream.read();
//
//        while(data!=-1){
//            outputStream.write(data);
//            data=inputStream.read();
//        }
//
//        outputStream.close();
//        inputStream.close();
//
//    }
//}
//package shallowanddeep;
//class Practice.Address{
//    String place;
//    Practice.Address(String place){
//        this.place=place;
//    }
//}
//class Practice.Student{
//    String name;
//    Practice.Address address;
//    Practice.Student(String name,Practice.Address address){
//        this.name=name;
//        this.address=address;
//    }
//    Practice.Student(Practice.Student s){
//        this.name=s.name;
//        this.address=s.address;// the both ref will be pointing to the same object
//    }
//}
//
//public class Main {
//    public static void main(String[] args) {
//         Practice.Address address=new Practice.Address("Kerala");
//
//         Practice.Student st1=new Practice.Student("Ram",address);
//
//         Practice.Student st2=new Practice.Student(st1);
//
//        System.out.println("Before :\n st1 address :"+st1.address.place+" st2 address :"+st2.address.place);
//
//        st2.address.place="Karnataka";
//
//        System.out.println("Before :\n st1 address :"+st1.address.place+" st2 address :"+st2.address.place);
//
//    }
//}
//package shallowanddeep;
//
//
//class Address{
//    String place;
//    Address(String place){
//        this.place=place;
//    }
//}
//class Student{
//    String name;
//    Address address;
//    Student(String name,Address address){
//        this.name=name;
//        this.address=address;
//    }
//    Student(Student s){
//        this.name=s.name;
//        this.address=new Address(s.address.place);//here both ref are pointing to the different objects
//    }
//}
//
// class Deep {
//    public static void main(String[] args) {
//        Address address=new Address("Kerala");
//
//         Student st1=new Student("Ram",address);
//
//         Student st2=new Student(st1);
//
//        System.out.println("Before :\n st1 address :"+st1.address.place+" st2 address :"+st2.address.place);
//
//        st2.address.place="Karnataka";
//
//        System.out.println("Before :\n st1 address :"+st1.address.place+" st2 address :"+st2.address.place);
//    }
//}
//Date date=new Date();
//        System.out.println(date.getMonth());//month will be started from 0
//
//        LocalDateTime dateTime=LocalDateTime.now();
//        System.out.println(dateTime);
//
//        LocalTime localTime=LocalTime.now();
//        System.out.println(localTime);
//
//        LocalDate localDate=LocalDate.now();
//        System.out.println(localDate);
//
//
//        Calendar calendar=Calendar.getInstance();//this will return the current date and time
//
//        System.out.println(calendar.get(Calendar.YEAR));
//        System.out.println(calendar.get(Calendar.MONTH));
//        System.out.println(calendar.get(Calendar.DATE));
//
//
//       Date date1=new Date();
//
//
//
//        SimpleDateFormat dsf=new SimpleDateFormat("yyyy-MM-dd");
//
//        String d=dsf.format(date1);
//
//
//
//        try {
//            Date dd=dsf.parse(d);
//            System.out.println(dd);
//        } catch (ParseException e) {
//            System.out.println(e);
//        }
//import java.io.FileInputStream;
//import java.io.FileOutputStream;
//import java.io.FileReader;
//import java.io.FileWriter;
//
//class Main{
//    static void main(String[] args) throws Exception{
//        FileInputStream fileInputStream = new FileInputStream("Text.txt");
//        int text ;
//
//        for (; (text = fileInputStream.read()) != -1;) {
//            System.out.print((char) text);
//        }
//
//
//        //FileOutputStream
//        FileOutputStream fileOutputStream = new FileOutputStream("NewText.txt");
//
//        byte[] words = new byte[]{66,67,68,69,70};
//        fileOutputStream.write(words);
//        System.out.println();
//        for (byte b : words) {
//            System.out.print((char) b);
//        }
//
//        System.out.println("\nAfter append");
//
//        FileOutputStream fileOutputStream1 = new FileOutputStream("NewText.txt",true);
//        byte[] words1 = new byte[]{71,72,73};
//        fileOutputStream1.write(words1);
//        for (byte b : words1) {
//            System.out.print((char) b);
//        }
//
//        //ByteStream file
//        String path = "D:/Desktop/Satyamev.png";
//
//        FileInputStream inputStream=new FileInputStream(path);
//        FileOutputStream outputStream=new FileOutputStream("copy.png");
//
//        int data=inputStream.read();
//
//        while(data!=-1){
//            outputStream.write(data);
//            data=inputStream.read();
//        }
//
//       String path1 = "C:/Users/Aakanksha/Documents/IMG20220317200219.jpg";
//        FileInputStream fileInputStream1 = new FileInputStream(path1);
//        FileOutputStream fileOutputStream2 = new FileOutputStream("ByteStream.jpg");
//
//        int data2 = fileInputStream1.read();
//        while(data2!=-1){
//            fileOutputStream2.write(data2);
//            data2=inputStream.read();
//        }
//
//        outputStream.close();inputStream.close();
//        fileOutputStream2.close();fileInputStream1.close();
//
//    }
//}
