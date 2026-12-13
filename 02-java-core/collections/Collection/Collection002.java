import Collection.Pessoa;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Scanner;

public class Collection002 {
    public static void main(String[] args) {
        Collection<Pessoa> pessoas = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);

        System.out.print("Quantas pessoas quer cadastrar? ");
        int qtd = scanner.nextInt();
        scanner.nextLine(); // Consumir quebra de linha

        for (int i = 0; i < qtd; i++) {
            Pessoa p = new Pessoa();

            System.out.print("Digite o nome da pessoa " + (i + 1) + ": ");
            String nome = scanner.nextLine();
            p.setNome(nome);

            System.out.print("Digite a idade da pessoa " + (i + 1) + ": ");
            int idade = scanner.nextInt();
            scanner.nextLine(); // Consumir quebra de linha
            p.setIdade(idade);

            pessoas.add(p);
        }

        /*** 1- Operacoes Agregadas
        pessoas.stream()
                .filter( e -> e.getNome().equalsIgnoreCase("Maria"))
                .forEach(e -> System.out.println(e.imprimir(pessoas)));

        pessoas.parallelStream()
                .filter( e -> e.getNome().equalsIgnoreCase("Maria"))
                .forEach(e -> System.out.println(e.imprimir(pessoas)));  **/





    }
}
