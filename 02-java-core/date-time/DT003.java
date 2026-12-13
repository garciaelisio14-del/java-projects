import java.time.DayOfWeek;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.Locale;

public class DT003 {
    //USANDO A ENUM DayOfWeek e Month

    public static void main(String[] args) {
        //Usando o DayOfWeek
      /**  DayOfWeek dias = DayOfWeek.FRIDAY;
        Locale locale = Locale.getDefault();

        System.out.println(dias.getDisplayName(TextStyle.FULL,locale));
        System.out.println(dias.getDisplayName(TextStyle.NARROW,locale));
        System.out.println(dias.getDisplayName(TextStyle.SHORT,locale)); **/

        System.out.println("------------------------------------------");
        //Usando o Month
        Month mes;
        //Month mes = Month.JANUARY;
        Locale locale = Locale.getDefault();
        System.out.println(Month.FEBRUARY.maxLength());// Verificar os dias do mes
        //System.out.println(mes.getDisplayName(TextStyle.FULL,locale));
        // System.out.println(mes.getDisplayName(TextStyle.NARROW,locale));
        //System.out.println(mes.getDisplayName(TextStyle.SHORT,locale));
    }
}
