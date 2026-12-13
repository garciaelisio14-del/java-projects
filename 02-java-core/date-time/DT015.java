import java.time.*;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.TimeZone;

public class DT015 {
    // Código de data e hora legado: Calendar, TimeZone, GregorianCalendar
    public static void main(String[] args) {
        // Calendar
        Calendar nt = Calendar.getInstance();
        ZonedDateTime zdt = ZonedDateTime.ofInstant(nt.toInstant(), ZoneId.systemDefault());
        System.out.println(zdt);

        // GregorianCalendar
        // Obtem uma instância do calendário com fuso horário do sistema
        Calendar cal = GregorianCalendar.getInstance();
        TimeZone tz = cal.getTimeZone(); // Fuso horário
        int tzOffset = cal.get(Calendar.ZONE_OFFSET); // Offset em milissegundos

        // Converte Calendar para ZonedDateTime corretamente
        ZonedDateTime zdt2 = cal.toInstant().atZone(tz.toZoneId());

        // Cria um novo GregorianCalendar a partir do ZonedDateTime
        GregorianCalendar newCal = GregorianCalendar.from(zdt2);

        // Converte para LocalDateTime, LocalDate e LocalTime
        LocalDateTime ldt = zdt2.toLocalDateTime();
        LocalDate dat = zdt2.toLocalDate();
        LocalTime time = zdt2.toLocalTime();

        // Impressões
        System.out.println("Fuso horário: " + tz.getID());
        System.out.println("Offset (ms): " + tzOffset);
        System.out.println("Novo GregorianCalendar: " + newCal.getTime());
        System.out.println("LocalDateTime: " + ldt);
        System.out.println("LocalDate: " + dat);
        System.out.println("LocalTime: " + time);

    }
}
