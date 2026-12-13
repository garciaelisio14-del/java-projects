import java.time.LocalDate;
import java.time.Month;
import java.time.temporal.TemporalAdjusters;

public class DT001 {
    public static void main(String[] args) {
        /**LocalDate today = LocalDate.now();
        LocalDate payday = today.with(TemporalAdjusters.lastDayOfMonth()).minusDays(0);
        System.out.println(payday); **/

        LocalDate dateBirth = LocalDate.of(2002, Month.NOVEMBER,05);
        LocalDate firstBirth = dateBirth.plusYears(18);
        System.out.println(firstBirth);

    }
}
