package FifthHandsOn;

public enum Command {
    UPPER, LOWER, REVERSE, COUNT
}

class CommandProcessor {
    void process(Command cmd, String text) {
        try {
            if (cmd == Command.UPPER) {
                System.out.println("UPPER " + text.toUpperCase());
            } else if (cmd == Command.LOWER) {
                System.out.println("LOWER " + text.toLowerCase());
            } else if (cmd == Command.REVERSE) {
                StringBuilder stringBuilder = new StringBuilder(text);
                System.out.println("REVERSE: " + stringBuilder.reverse());
            } else if (cmd == Command.COUNT) {
                String[] words = text.split(" ");
                int count = 0;

                for (int i = 0; i < words.length; i++) {
                    if (!words[i].isEmpty()) {
                        count++;
                    }

                } System.out.println("The length of the (string) is: " + count);

            }
        } catch (NullPointerException e) {
            System.out.println("Error: Input cannot be null.");
        } catch (Exception e) {
            System.out.println("Error occurred: " + e.getMessage());
        } finally {
            System.out.println("Command finished");
            System.out.println("---------------------------------------");
        }
    }

    void process(String text) {
        try {
            StringBuilder stringBuilder = new StringBuilder(text);

            stringBuilder.append(" SYSTEM");
            stringBuilder.insert(0, "MSG: ");
            System.out.println("Output: " + stringBuilder);

            stringBuilder.reverse();
            System.out.println("Reversed: " + stringBuilder);
        } catch (NullPointerException e) {
            System.out.println("Error: Input cannot be null.");
        } catch (Exception e) {
            System.out.println("Error occurred: " + e.getMessage());
        } finally {
            System.out.println("Command finished");
        }
    }

    public static void main(String[] args) {
        CommandProcessor commandProcessor = new CommandProcessor();
        commandProcessor.process(Command.UPPER, "Java programming language");
        commandProcessor.process(Command.COUNT, "Java programming language");
        commandProcessor.process("Hello");
    }
}
