package Assignments;

public class Demo {
    int id;

    Demo(int id){
        this.id = id;
    }

    @Override
    protected void finalize(){
        System.out.println("Object " + id + " is distroyed ");
    }
}

class DemoProcess{
    static void main(String[] args) {
        Demo demo1 = new Demo(1);
        demo1 = null;

        Demo demo2 = new Demo(2);
        Demo demo3 = new Demo(3);

        demo2 = demo3;

        System.gc();
    }
}
