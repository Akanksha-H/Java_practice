package SixthHandsOn;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateConversion {
    static void main(String[] args) throws Exception {
        Date date = new Date();
        System.out.println("Currunt date " + date);

        SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        String formattedDate = formatter.format(date);
        System.out.println("Date into a formatted String "  + formattedDate);

        Date date1 =formatter.parse(formattedDate);
        System.out.println("Parse date " + date1);
    }
}
