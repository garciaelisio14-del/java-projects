import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;

public class DT007 {
    //Uando As Classes de data e hora : ZoneIdDateTime, OffsetDateTime e OffsetTime
    public static void main(String[] args) {

        /**+ ZoneIdDateTime
        DateTimeFormatter format = DateTimeFormatter.ofPattern("MM d yy hh:mm:s");
        LocalDateTime leaving = LocalDateTime.of(2013, Month.JULY, 20,19,40);
        ZoneId leavingZone = ZoneId.of("America/Los Angeles");
        ZonedDateTime dup = ZonedDateTime.of(leaving,leavingZone);

        try {
            String out1 = dup.format(format);
            System.out.println(" Leaving : %s(%s) %n " + out1 + leavingZone);
        }catch (DateTimeException exc){
            System.out.println(" %s can´t be formatted ! %n " + dup);
            throw exc;
        }
        ZoneId arravingZone = ZoneId.of("Asia/Toquio");
        ZonedDateTime arrive = dup.withZoneSameInstant(arravingZone).plusMinutes(650);

        try {
            String out2 = arrive.format(format);
            System.out.println(" Arriving %s ( %s ) %n " + out2 + arravingZone);
        }catch (DateTimeException exc){
            System.out.println(" %s can´t be formatted ! %n " + arrive);
            throw exc;
        }

        if (arravingZone.getRules().isDaylightSavings(arrive.toInstant())) {
            System.out.println("(%s daylight saving time will be in effect.) %n " + arravingZone);
        }else{
            System.out.println("(%s standard time will be in effect.) %n " + arravingZone);
        } ***/

        //OffsetDateTime
        LocalDateTime locale = LocalDateTime.now();
        //LocalDateTime locale = LocalDateTime.of(2025, Month.MAY, 15 , 23, 59);
        ZoneOffset off = ZoneOffset.of("-08:00");
        OffsetDateTime offSet = OffsetDateTime.of(locale,off);
        OffsetDateTime lasThrusday = OffsetDateTime.now().with(TemporalAdjusters.lastInMonth(DayOfWeek.THURSDAY));
        System.out.println(offSet);
        System.out.println(" A ultima quinta-feira de Maio de 2025 é %sth %n" + lasThrusday.getDayOfMonth());

    }
}
