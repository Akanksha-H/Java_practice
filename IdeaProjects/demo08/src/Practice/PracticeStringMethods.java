package Practice;

public class PracticeStringMethods {

    public static void main(String[] args) {
        String string01 = "Aakanksha";
        String string02 = "Aakanksha";
         String string03 = "Aasma is blue";
         String string04 = new String("Aasma is blue");
         String string05 = "AAKANKSHA";
         String string06 = "Aakanskha";
        String string07 = new String("Aasma is lue");
        String string08 = new String("Aasma is blue");
        String string09 = new String("Aakanksha");

        System.out.println("Print lenth");
        System.out.println(string01.length());

        System.out.println("----------------------------");
        System.out.println("Print character");
        System.out.println(string01.charAt(5));

        System.out.println("----------------------------");
        System.out.println("Print sub string");
        System.out.println(string03.substring(5));

        System.out.println("----------------------------");
        System.out.println("print equals or not");
        System.out.println(string01.equals(string02)); //true ; checks the value ae well as index order and is case sensitive
        System.out.println(string01.equals(string03));// false ; diff value
        System.out.println(string01.equals(string05));// false ; case sensitive
        System.out.println(string01.equals(string06));// flase ; index in wrong order
        System.out.println(string03 == string04); //false : 3 is in string pool, 4 is in heap
        System.out.println(string04 == string07);// flase: poninting to diff obj and has diff value
        System.out.println(string04 == string08);// flase : pointitng to diff objects
        System.out.println(string01 == string02);//true : becasue pointing to same obj "Aakanksha"
        System.out.println(string01 == string05);
        System.out.println(string01.equals(string09));

        string08 = "Asma is not blue";
        System.out.println(string08);

        System.out.println("----------------------------");
        System.out.println("Ignorecase");
        System.out.println(string01.equalsIgnoreCase(string05));


        System.out.println("----------------------------");
        System.out.println("COnvert uppercase");
        System.out.println(string01.toUpperCase());

        System.out.println("----------------------------");
        System.out.println("convert lowercase");
        System.out.println(string05.toLowerCase());

        System.out.println("----------------------------");
        System.out.println("contains");
        System.out.println(string03.contains("lue"));

        System.out.println("----------------------------");
        System.out.println("replace");
        System.out.println(string02.replace('z', 'e'));//Java does not change the original string02 variable.
        // Instead, it creates a brand new string in memory and prints that.
        System.out.println(string02.replace("aaka", "aka"));
    }
}
