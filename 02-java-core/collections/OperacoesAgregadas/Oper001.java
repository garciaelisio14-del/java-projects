import java.util.ArrayList;
import java.util.List;

public class Oper001 {
    public static void main(String[] args) {

        List<Pessoa> pessoas = new ArrayList<>();
        Pessoa.adicinar(pessoas);
      //  pessoas.stream().filter(e -> e.getSexo().equalsIgnoreCase("M") && e.getIdade() >= 18).forEach(e -> System.out.println(e.getNome()));

       double media = pessoas.stream().filter(p -> p.getSexo().equalsIgnoreCase("M")).mapToDouble(Pessoa::getIdade).average().getAsDouble();
       System.out.println(" Media das idades de todos sexo masculinos :" + media);
    }
}
