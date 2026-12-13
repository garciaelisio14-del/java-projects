import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Oper003 {
    public static void main(String[] args) {
      List<Pessoa> pessoas = new ArrayList<>();


        Pessoa.adicinar(pessoas);
        /**
        //Usando o metodo stream collect
        Double media = pessoas.stream().filter(e -> e.getSexo().equalsIgnoreCase("M")).collect(Collectors.averagingInt(Pessoa::getIdade ));
        System.out.println(" Media das idades de todos sexo masculinos :" + media);


        Pessoa.adicinar(pessoas);
        List<String> m = pessoas.stream().filter(e -> e.getSexo().equalsIgnoreCase("M")).map(p -> p.getNome()).collect(Collectors.toList());
        System.out.println(" Os nomes masculinos são :" + m);

        Map<String, List<Pessoa>> map = pessoas.stream().collect(Collectors.groupingBy(Pessoa::getSexo));
        System.out.println(" Agrupamento das pessoas " + map + " . "); **/

        Map<String, List<String>> map = pessoas.stream().collect(Collectors.groupingBy(Pessoa::getSexo,
                Collectors.mapping(Pessoa::getNome,Collectors.toList())));
        System.out.println(" Agrupamento das pessoas " + map + " . ");


    }
}
