package FourthHandsOn;

public class Student {
    String id;
    String name;

    Student( String id, String name){
        this.name = name;
        this.id = id;
        System.out.println("Stident created with ID = " + id + " and Name = " + name);
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Student distroyed");
    }

    static void createStudent(){
        Student student01 = new Student("001", "Rajesh");
        Student student02 = new Student("002", "Rakesh");
    }

     static void main(String[] args) {
        createStudent();
        System.gc();
    }
}
