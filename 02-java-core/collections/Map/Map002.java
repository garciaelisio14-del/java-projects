import java.util.HashMap;
import java.util.Map;

public class Map002 {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        for (String a : args){
            map.compute(a, (k, freg) -> (freg == null) ? 1 : freg + 1);
        }
        System.out.println(map.size() + " palavras distintas .");
        System.out.println(map);
    }
}
