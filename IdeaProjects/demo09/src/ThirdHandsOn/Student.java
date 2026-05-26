package ThirdHandsOn;

import java.io.*;

public class Student implements Serializable {
    int id;
    String name;
    double marks;

    public Student(int id, String name, double marks){
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    static void main(String[] args) throws Exception {
        Student student = new Student(45124, "Asthik",85.50);
        FileOutputStream fileOutputStream =  new FileOutputStream("student.ser");
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);

        objectOutputStream.writeObject(student);

        FileInputStream fileInputStream = new FileInputStream("student.ser");
        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);

        Student student1 = (Student)objectInputStream.readObject();
        System.out.println("Student details:" + "\n Student ID : " + student1.id + "\n Student name : " + student1.name +
                "\n Student marks " + student1.marks);
    }
}
