import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentMap;
import java.util.stream.Collectors;

public class Oper004 {
    public static void main(String[] args) {
        //Usando Paralelismo
        List<Pessoa> pessoas = new ArrayList<>();
        Pessoa.adicinar(pessoas);

        //pessoas.parallelStream().filter(a -> a.getNome().contains("i")).filter(a -> a.getIdade() >= 18).forEach(a -> System.out.println(a.getNome()));

        //Usando reducao simultanea - Paralelismo
        ConcurrentMap<Pessoa,List<Pessoa>> map = pessoas.parallelStream().collect(java.util.stream.Collectors.groupingByConcurrent(e -> e));
        System.out.println(map);
    }
}
