package Strings.StringBuilder;

public class StringBuilderExemplo {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Aprendendo StringBuilder");

        // Adicionar
        sb.append(" em Java");
        System.out.println("Após append: " + sb);

        // Inserir
        sb.insert(10, "muito ");
        System.out.println("Após insert: " + sb);

        // Substituir
        sb.replace(0, 10, "Estudando");
        System.out.println("Após replace: " + sb);

        // Remover
        sb.delete(8, 14);
        System.out.println("Após delete: " + sb);

        // Reverter
        sb.reverse();
        System.out.println("Após reverse: " + sb);

        // Comprimento e capacidade
        System.out.println("Comprimento: " + sb.length());
        System.out.println("Capacidade: " + sb.capacity());
    }
}

