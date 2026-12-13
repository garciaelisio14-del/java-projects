import java.util.*;
import java.util.stream.Collectors;

public class Collection003 {
    public static void main(String[] args) {

        Collection<Operacao> operacoes = new java.util.HashSet<>();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a quantidades a ser somada: ");
        int qtd = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < qtd; i++) {

            Operacao operacao = new Operacao(0,0);
            System.out.println(" Digite o primeiro valor: ");
            operacao.setSomar(scanner.nextInt());
            scanner.nextLine();

            System.out.println(" Digite o segundo valor: ");
            operacao.setSomando(scanner.nextInt());

            operacoes.add(operacao);

        }

        /*** 2 - ForEach
        for (Operacao operacao : operacoes){
            System.out.println("Soma: " + operacao.somartorio());
        }

        String unida = operacoes.stream()
                .map(Object::toString)
                .collect(Collectors.joining(" , ", "Lista de Operacoes: ", ""));

        System.out.println(unida);

        Integer total = operacoes.stream()
                .collect(Collectors.summingInt(Operacao::somartorio));
        System.out.println("Total: " + total); **/



        Iterator<Operacao> iterator = operacoes.iterator();
        StringBuilder builder = new StringBuilder("Lista de Operações: ");

        while (iterator.hasNext()) {
            Operacao op = iterator.next();
            builder.append(op.toString());
            if (iterator.hasNext()) {
                builder.append(" , ");
            }
        }

        System.out.println(builder.toString());

    }


}
