import java.time.LocalDateTime;
import java.time.Month;
import java.time.chrono.HijrahDate;
import java.time.chrono.JapaneseDate;
import java.time.chrono.MinguoDate;
import java.time.chrono.ThaiBuddhistDate;

public class DT014 {
    //Conversao de data nao ISO
    public static void main(String[] args) {
        LocalDateTime date = LocalDateTime.now();
        JapaneseDate jDate = JapaneseDate.from(date);
        HijrahDate hDate = HijrahDate.from(date);
        MinguoDate mDate = MinguoDate.from(date);
        ThaiBuddhistDate tDate = ThaiBuddhistDate.from(date);

        System.out.println(" Data e hora actual " + date + " ,  " + jDate + " , " + hDate + " , " + mDate + " e  " + tDate);
    }
}
