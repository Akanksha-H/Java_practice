package FourthAssignment;

public interface MessageService {
    void sendMessage(String message);
}

class Main {
    static void main(String[] args) {

        MessageService messageService = (message) -> {
            System.out.println("Input messege is " + message);
            System.out.println(message.toUpperCase());
            System.out.println("Length of messege " + message.length());
        };

        messageService.sendMessage("Java is powerful");
    }
}

