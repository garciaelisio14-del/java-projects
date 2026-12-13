import java.time.*;
import java.time.temporal.ChronoUnit;

public class DT013 {
    //Classe Duration : Periodo e Duracao
    public static void main(String[] args) {
        /*** Duration
        Instant t1 = Instant.now();
        Instant t2 = Instant.ofEpochSecond(0);
        long ns = Duration.between(t1,t2).toNanos();
        System.out.println(ns);

        Instant start = Instant.now();
        Duration grep = Duration.ofSeconds(10);
        Instant later = start.plus(grep);
        System.out.println(later); ***/

        //Period
        LocalDate today = LocalDate.of(2025, Month.MAY,16);
        LocalDate birthday = LocalDate.of(2002, Month.NOVEMBER,5);
        Period p = Period.between(birthday,today);
        long p2 = ChronoUnit.DAYS.between(birthday,today);
        System.out.println(" Tu tens " + p.getYears() + " anos " + p.getMonths() + " meses, e " + p.getDays() + " dias e " + p2 + " dias totais." );

        LocalDate birth = LocalDate.of(2002, 11,5);
        LocalDate nextBirth = birth.withYear(today.getYear());
        if (nextBirth.isBefore(today) || nextBirth.isEqual(today)){
            nextBirth = nextBirth.plusYears(1);
        }
        Period p1 = Period.between(today,nextBirth);
        long p3 = ChronoUnit.DAYS.between(today,nextBirth);
        System.out.println(" Aqui esta " + p1.getMonths() + " meses, e " + p.getDays() + " dias para o proximo aniversario " + p3 + " dias totais.");

    }
}
