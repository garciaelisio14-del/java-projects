import java.time.*;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;

public class DT004 {
    //Classes de Data : LocalDate, YearMonth e Year
    public static void main(String[] args) {
        //DayOfWeek dias = LocalDate.of(2025, Month.MAY,15).getDayOfWeek();
       // System.out.println(dias);

        /**LocalDate
        LocalDate dat = LocalDate.of(2025, Month.MAY, 15);
        TemporalAdjuster adj = TemporalAdjusters.next(DayOfWeek.WEDNESDAY);
        LocalDate nextWeek = dat.with(adj);
        System.out.println(dat + "------" + nextWeek); **/

        /** YearMonth
        YearMonth dat = YearMonth.now();
        System.out.println(dat + "  "  + dat.lengthOfMonth());
        YearMonth dat1 = YearMonth.of(2025, Month.MAY);
        System.out.println(dat1 + "  "  + dat1.lengthOfMonth()); **/

        //Uando o Month e Year
        MonthDay dat = MonthDay.of(Month.FEBRUARY,29);
        boolean validheapYear = dat.isValidYear(2025);
        System.out.println(validheapYear);

        Year ano = Year.of(2025);
        boolean valid = ano.isLeap();
        System.out.println(valid);

    }
}
