package StringSecondHandsOn;

public class StringTracker {

    static void main(String[] args) {
        String s1 = "Java";
        String s2 = "Java";
        String s3 = new String("Java");
        String s4 = new String("Java");
        String s5 = s3;

        // One object for s1 and s2 is created in the String Constant Pool with the content "Java".
        // Two separate objects in the main Heap memory, both with the content "Java".
        System.out.println("REsult of comparision------------");

        System.out.println("s1 == s2 " + (s1 == s2));
        // s1 == s2 => true because both s1 and s2 refer to the same single "Java" object in the String Constant Pool.

        System.out.println("s1 == s3 " + (s1 == s3));
        //s1 == s3 => false, because s1 refers to an object in String Constant Pool and s3 refers to an object in heap

        System.out.println("s3 == s4 " + (s3 == s4));
        //s3 == s4 => false, because new keyword will refer to new object so two diff objects here in the main Heap memory

        System.out.println("s3 == s5 " + (s3 == s5));
        //s3 == s5=> true because s5 was directly assigned the reference of s3,
        // thats why they both point to the exact same object in the main Heap memory.

        System.out.println("s1.equals(s3): " + s1.equals(s3));
        //s1.equals(s3)=> true because the .equals() method compares the content of the strings
    }
}
