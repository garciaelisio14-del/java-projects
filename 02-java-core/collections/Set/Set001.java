import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

public class Set001{
    public static void main(String[] args) {


        Set<Pessoa> lista = new HashSet<>();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Quantas pessoas quer cadastrar? ");
        int qtd = scanner.nextInt();
        scanner.nextLine(); // Consumir quebra de linha

        for (int i = 0; i < qtd; i++) {
            Pessoa p = new Pessoa();

            System.out.print("Digite o nome da pessoa " + (i + 1) + ": ");
            p.setNome(scanner.nextLine());

            System.out.print("Digite a idade da pessoa " + (i + 1) + ": ");
            p.setIdade(scanner.nextInt());
            scanner.nextLine(); // Consumir quebra de linha


            lista.add(p);
        }

        /***
        System.out.println("\n--- Lista de Pessoas ---");
        Pessoa.imprimir(lista); ***/

         Set<String> nomes = lista.stream()
                 .map(Pessoa::getNome)
                 .collect(Collectors.toCollection(TreeSet::new));
         System.out.println(" Lista de Nomes :  " + nomes + "");


        scanner.close();
    }
}
