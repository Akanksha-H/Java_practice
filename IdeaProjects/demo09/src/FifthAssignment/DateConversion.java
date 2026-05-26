package FifthAssignment;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class DateConversion {
    static void main(String[] args) throws Exception {
        Date date = new Date();
        System.out.println("Currunt date " + date);

        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        String formattedDate = formatter.format(date);
        System.out.println("Date into a formatted String "  + formattedDate);

        Date date1 =formatter.parse(formattedDate);
        System.out.println("Parse date " + date1);

        Calendar cal = Calendar.getInstance();
        cal.setTime(date);

        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH) + 1;
        int day = cal.get(Calendar.DAY_OF_MONTH);

        System.out.println("\n--- Calendar Details ---");
        System.out.println("Year  : " + year);
        System.out.println("Month : " + month);
        System.out.println("Day   : " + day);
    }
}
