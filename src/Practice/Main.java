package Practice;

class Main {
    static void main(String[] args) {
    ClassA classA = new ClassA(12,12);
     ClassA classb = new ClassA(14,56);
     ClassA classc = new ClassA(125,124);

     //Nulling a Reference variable

     classA = null;
     classb = null;
     classc = null;

        System.gc();

     //Reassigning a reference variable

     classb = classA; //class b is now empty so classB obj will be deleated

        System.gc();

        //Island of Isolation
        classA.classd = classb;
        classc.classd = classA;

        classb = null;
        classA = null;

        Runtime.getRuntime().gc();
    }
}