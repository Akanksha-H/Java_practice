package FifthHandsOn;

public class Dog extends Animal{
    Dog(){
        System.out.println("Dog created");
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Object distroyed");
    }
}
