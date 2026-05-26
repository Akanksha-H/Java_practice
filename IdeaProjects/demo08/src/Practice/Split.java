package Practice;

public class Split {
    static void main(String[] args) {
        split();
        smallest();
    }

    static void split(){
        String inputString = "Java is easy language";
        String[] words = inputString.split(" ");
        String maxLength = "";

        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > maxLength.length()) {
                maxLength = words[i];
            }
        }
        System.out.println("The length of the largest element (string) is: " + maxLength);
    }

    static void smallest(){
        String inputString = "Java is easy language";
        String[] words = inputString.split(" ");
        String minLength = words[0];

        for (int i = 0; i < words.length ; i++) {
            if (words[i].length() < minLength.length()) {
                minLength = words[i];
            }
        }
        System.out.println(minLength);
    }

//    static void same(){
//        String inputString = "Java is easy language";
//        String[] words = inputString.split(" ");
//        String same = words[0];
//        for (int i = 0; i < words.length; i++) {
//            if(words == same){
//
//            }
//        }
//    }

}
