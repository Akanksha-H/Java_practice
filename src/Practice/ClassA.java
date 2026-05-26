package Practice;

public class ClassA {
    int a;
    int b;

    //Island of Isolation
    ClassA classd;

    ClassA(int a, int b){
        this.a = a;
        this.b = b;
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("cleaning up objects");
    }
}
