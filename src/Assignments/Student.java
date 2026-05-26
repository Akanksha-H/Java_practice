package Assignments;

public class Student {
    int id;
    String name;

    Student(int id, String name){
        this.id = id;
        this.name = name;
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Student object distroyed");
    }

    static void main(String[] args) {
        Student student1 = new Student(1, "Mohit");
        Student student2 = new Student(2, "Lakshmi");

        student1 = null;

        System.gc();
        System.out.println(student1);
        System.out.println(student2.name);
    }
}
