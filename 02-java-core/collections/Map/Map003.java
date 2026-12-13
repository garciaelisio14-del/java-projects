import java.util.*;
import java.io.IOException;

public class Map003 {
    public static void main(String[] args) {
        int minGroups = Integer.parseInt(args[1]);

        Map<String, List<String>> map = new HashMap<>();
        try{
            Scanner s = new Scanner(System.in);
            while(s.hasNext()){
                String word = s.next();
                String alpha = alphabetize(word);
                List<String> list = map.get(alpha);
                if (list == null)
                    map.put(alpha, list = new ArrayList<>());
                list.add(word);
            }
        } catch (Exception e) {
            System.out.println(" ---- " + e );
            System.exit(1);
        }
        for (var l : map.values()) {
            if (l.size() >= minGroups)
                System.out.println(l.size() + " : " + l);
        }
    }

    public static String alphabetize(String s){
        char [] chars = s.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }
}

