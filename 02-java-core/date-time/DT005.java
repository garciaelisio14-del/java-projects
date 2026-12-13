import java.time.Instant;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.ZoneId;

public class DT005 {
    // Classes Data e Hora : LocalDateTime

    public static void main(String[] args) {
        System.out.println(LocalDateTime.now());
        System.out.println(LocalDateTime.of(2025, Month.MAY,15,23,10));
        System.out.println(LocalDateTime.ofInstant(Instant.now(), ZoneId.systemDefault()));
        System.out.println(LocalDateTime.now().plusMonths(6));
        System.out.println(LocalDateTime.now().minusMonths(6));

    }
}
