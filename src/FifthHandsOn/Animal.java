package FifthHandsOn;

public class Animal {
    Animal(){
        System.out.println("Animal created");
    }
}

class Main{
    static void main(String[] args) {
        Animal animal = new Dog();
        animal = null;
        System.gc();
    }
}
