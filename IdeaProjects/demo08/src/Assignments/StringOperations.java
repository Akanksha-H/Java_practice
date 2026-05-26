package Assignments;

public class StringOperations {
    static void main(String[] args) {
        int iterations = 10000;

        long startTime = System.nanoTime();
        String string = "Java";
        for (int i = 1; i < iterations; i++) {
            System.out.println(string);
        }
        long stringTime = System.nanoTime() - startTime;

        System.out.println("Time for String " + stringTime);

        startTime = System.nanoTime();
        StringBuffer sBuffer = new StringBuffer();
        for (int i = 0; i < iterations; i++) {
            sBuffer.append("Java");
        }
        long bufferTime = System.nanoTime() - startTime;
        System.out.println("Time for String BUffur " + bufferTime);

        startTime = System.nanoTime();
        StringBuilder sBuilder = new StringBuilder();
        for (int i = 0; i < iterations; i++) {
            sBuilder.append("Java");
        }
        long builderTime = System.nanoTime() - startTime;
        System.out.println("Time for String Builder " + builderTime);

    }
}
