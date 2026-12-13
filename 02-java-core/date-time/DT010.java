import java.time.Instant;
import java.time.LocalDate;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;
import java.time.temporal.IsoFields;

public class DT010 {
    // Pacote Temporal : Temporal e TemporalAcessor

    public static void main(String[] args) {
        /***
        boolean isSupported = LocalDate.now().isSupported(ChronoField.CLOCK_HOUR_OF_DAY);
        //int time = LocalDate.now().get(ChronoField.MILLI_OF_SECOND);
        int qoy = LocalDate.now().get(IsoFields.QUARTER_OF_YEAR);
        System.out.println(isSupported);
       // System.out.println(time);
        System.out.println(qoy); ***/

        //ChronoUnit
        Instant ins = Instant.now();
        boolean isSupported = ins.isSupported(ChronoUnit.DAYS);
        System.out.println(isSupported);

    }
}
