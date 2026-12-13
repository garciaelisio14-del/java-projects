import java.time.*;
import java.time.temporal.*;

public class DT012 {
    //Consulta Temporal : TemporalQuery (Consultas predefinidas e Personalizadas);
    public static void main(String[] args) {
        /*** Consultas Predefinidas
        TemporalQuery<TemporalUnit> query = TemporalQueries.precision();
        System.out.println(LocalDate.now().query(query));
        System.out.println(LocalDateTime.now().query(query));
        System.out.println(Year.now().query(query));
        System.out.println(YearMonth.now().query(query));
        System.out.println(Instant.now().query(query)); ***/

        //Personalizada
        LocalDate data1 = LocalDate.of(2025, 4, 3);
        LocalDate data2 = LocalDate.of(2025, 12, 25);

        System.out.println("É aniversário da família? " + isFamilyBirthday(data1));
        System.out.println("É aniversário da família? " + isFamilyBirthday(data2));


    }

    public static Boolean isFamilyBirthday(TemporalAccessor date){
        int mes = date.get(ChronoField.MONTH_OF_YEAR);
        int day = date.get(ChronoField.DAY_OF_MONTH);
        if ((mes == Month.APRIL.getValue()) && (day == 3))
            return Boolean.TRUE;
        if ((mes == Month.JUNE.getValue()) && (day == 18))
            return Boolean.TRUE;
        if ((mes == Month.MAY.getValue()) && (day == 29))
            return Boolean.TRUE;
        return Boolean.FALSE;
    }
}
