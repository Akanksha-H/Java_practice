package StringFifthHandsOn;

public class CharacterFrequency {
    String string;

    CharacterFrequency(String string){
        this.string = string;
    }

    public void countFrequency() {

        int[] counts = new int[1000];

        for (int i = 0; i < string.length(); i++) {
            char c = string.charAt(i);
            counts[c]++;
        }

        for (int i = 0; i < string.length(); i++) {
            char c = string.charAt(i);
            if (counts[c] != 0) {
                System.out.println(c + " : " + counts[c]);
                counts[c] = 0;
            }
        }
    }

    public static void main(String[] args) {
        CharacterFrequency freq = new CharacterFrequency("programming");
        freq.countFrequency();
    }
}
