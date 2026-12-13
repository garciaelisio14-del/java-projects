import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class DT006 {
    //Classes de fuso horario e deslocamento : ZoneId e ZoneOffset
    public static void main(String[] args) {
        //Imprimir vários fuso horarios
        Set<String> allZones = ZoneId.getAvailableZoneIds();
        LocalDateTime dat = LocalDateTime.now();
        List<String> zoneList = new ArrayList<>(allZones);
        Collections.sort(zoneList);

        for(String s : zoneList){
            ZoneId zone = ZoneId.of(s);
            ZonedDateTime zdt = dat.atZone(zone);
            ZoneOffset offset = zdt.getOffset();
            int secondsOfHour = offset.getTotalSeconds() % (60 * 60);
            String out = String.format(" %35s %10s%n ",zone,offset);
                if (secondsOfHour != 0){
                    System.out.println(out);
                }
        }
    }
}
