import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Set;

public class Set003 {

    static Integer s1 = 1;
    static Integer s2 =  20;
    public static void main(String[] args) {
        /***
        Set<Type> uniao = new HashSet<>();
        uniao.add(s1.getClass());
        uniao.add(s2.getClass());
        System.out.println(uniao);

        Set<Type> intersecao = new HashSet<>();
        intersecao.add(s1.getClass());
        intersecao.add(s2.getClass());
        intersecao.retainAll(uniao);
        System.out.println(intersecao);

        Set<Type> diferenca = new HashSet<>();
        diferenca.add(s1.getClass());
        diferenca.add(s2.getClass());
        diferenca.removeAll(uniao);
        System.out.println(diferenca); ***/

        Set<String> uniques = new HashSet<>();
        Set<String> dups = new HashSet<>();

        for (String arg : args)
            if (!uniques.add(arg))
                dups.add(arg);
            uniques.removeAll(dups);
            System.out.println(uniques + " " + dups);

    }
}
