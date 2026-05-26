package FifthAssignment;

public class TextProcessor {
    void execute(TextCommand command, String text) {
        try {
            switch (command) {
                case REVERSE:
                    System.out.println("Input = " + text);
                    System.out.println(new StringBuilder(text).reverse());
                    System.out.println("-------------------------");
                    break;
                case UPPER:
                    System.out.println("Input = " + text);
                    System.out.println(text.toUpperCase());
                    System.out.println("-------------------------");
                    break;
                case COUNT:
                    System.out.println("Input = " + text);
                    String[] words = text.split(" ");
                    int count = 0;

                    for (int i = 0; i < words.length; i++) {
                        if (!words[i].isEmpty()) {
                            count++;
                        }

                    } System.out.println("The length of the (string) is: " + count);
                    System.out.println("-------------------------");
                    break;
                case APPEND:
                    System.out.println("Input = " + text);
                    System.out.println(text + " - processed");
                    System.out.println("-------------------------");
                    break;
                default:
                    System.out.println("Invalid command.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Processing completed.");
        }
    }
}

 class Main {
    public static void main(String[] args) {
        TextProcessor processor = new TextProcessor();

        processor.execute(TextCommand.REVERSE, "Java");
        processor.execute(TextCommand.UPPER, "hello world");
        processor.execute(TextCommand.COUNT, "Java is powerful");
        processor.execute(TextCommand.APPEND, "File1");
    }
}
