import java.lang.reflect.Type;
import java.util.*;

public class List002 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        for (String s : args){
            list.add(s);
            Collections.shuffle(list, new Random());
            System.out.println(list);
        }

    }

    public static void shuffle(List<?> list, Random nd){
        for (int i = list.size() ; i > 1; i--) {
               swap(list, i-1, nd.nextInt(i));
        }
    }
    public static <E> void swap(List<E> list, int i, int j){
        E temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }

}
