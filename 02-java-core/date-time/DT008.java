import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;

public class DT008 {
    // CLASSE INSTANTANEA (INSTANT)
    public static void main(String[] args) {

        Instant times = Instant.now();
        System.out.println(times);

        Instant oneHour = Instant.now().plus(1, ChronoUnit.HOURS);
        System.out.println(oneHour);

        Long seconds = Instant.ofEpochSecond(0).until(Instant.now(), ChronoUnit.SECONDS);
        System.out.println(seconds);


        LocalDateTime dt = LocalDateTime.ofInstant(times, ZoneId.systemDefault());
        System.out.println("" + dt.getMonth() + dt.getDayOfMonth() + dt.getYear() + dt.getHour() + dt.getMinute());

    }
}
