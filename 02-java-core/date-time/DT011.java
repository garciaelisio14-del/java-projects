import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.temporal.Temporal;
import java.time.temporal.TemporalAdjusters;

public class DT011 {
    //Interface Temporal : AjustadorTemporal( Ajustador Predefinidos e Ajustador personalizados)
    public static void main(String[] args) {
        /** Ajustador Predefinidos
        LocalDate dat = LocalDate.of(2025, Month.MAY,16);
        DayOfWeek datw = dat.getDayOfWeek();
        System.out.println(dat + "----" + datw);
        System.out.println(dat.with(TemporalAdjusters.firstDayOfMonth()));
        System.out.println(dat.with(TemporalAdjusters.firstInMonth(DayOfWeek.MONDAY)));
        System.out.println(dat.with(TemporalAdjusters.lastDayOfMonth()));
        System.out.println(dat.with(TemporalAdjusters.firstDayOfNextMonth()));
        System.out.println(dat.with(TemporalAdjusters.firstDayOfNextYear()));
        System.out.println(dat.with(TemporalAdjusters.firstDayOfYear())); **/

        // Ajustador Personalizado
        LocalDate dataOriginal = LocalDate.of(2025, 5, 10); // exemplo
        DT011 ajustador = new DT011();

        LocalDate dataAjustada = (LocalDate) ajustador.adjusteInto(dataOriginal);

        System.out.println("Data original: " + dataOriginal);
        System.out.println("Data ajustada: " + dataAjustada);

    }

    public Temporal adjusteInto(Temporal input){
      LocalDate date = LocalDate.from(input);
      int day;
      if (date.getDayOfMonth() < 15 ){
          day = 15;
      }else {
          day = date.with(TemporalAdjusters.lastDayOfMonth()).getDayOfMonth();
      }
       date = date.withDayOfMonth(day);
      if (date.getDayOfWeek() == DayOfWeek.SATURDAY || date.getDayOfWeek() == DayOfWeek.SUNDAY){
          date = date.with(TemporalAdjusters.previous(DayOfWeek.FRIDAY));
      }
      return input.with(date);
    }
}
