package ThirdHandsOn;

public class Message {
    protected String text;

    Message(String text) {
        this.text = text;
    }

     void display() {
        System.out.println("Original Message: " + text);
    }
}

 class AdvancedMessage extends Message{

    AdvancedMessage(String text) {
        super(text);
        super.display();
    }

     @Override
     void display() {
         StringBuilder stringBuilder = new StringBuilder(text);

         stringBuilder.append(" World");
         System.out.println(stringBuilder);

         stringBuilder.reverse();
         System.out.println(stringBuilder);

         stringBuilder.reverse();

         stringBuilder.insert(0, "THis is ");
         System.out.println(stringBuilder);

         stringBuilder.setCharAt(1, 'h');
         System.out.println(stringBuilder);

         stringBuilder.delete(4,7);
         System.out.println(stringBuilder);
     }

     static void main(String[] args) {
         AdvancedMessage advancedMessage = new AdvancedMessage("Java");
         advancedMessage.display();
     }
 }
