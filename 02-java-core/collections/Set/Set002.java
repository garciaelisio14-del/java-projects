import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class Set002 {
    public static void main(String[] args) {

        /**
        Set<String> distw = Arrays.asList(args).stream().collect(Collectors.toSet());
        System.out.println(distw.size() + " distintos"); **/

        Set<String> s = new HashSet<>();
        for (String arg : args) {
            s.add(arg);
            System.out.println(s.size() + "" + s );
        }
    }
}
