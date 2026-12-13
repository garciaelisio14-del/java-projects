package Strings.StringBuilder;

public class ExemploStringBuilder {
    /**
     * @param args
     */
    public static void main(String[] args) {
        // Construtor padrão
        StringBuilder sb1 = new StringBuilder();

        // Construtor com uma string
        StringBuilder sb2 = new StringBuilder("Olá, StringBuilder!");

        // Construtor com capacidade inicial
        StringBuilder sb3 = new StringBuilder(50);

        StringBuilder sb = new StringBuilder("Olá, Mundo!");

        System.out.println("Comprimento: " + sb.length());       // Saída: 11
        System.out.println("Capacidade: " + sb.capacity());     // Saída: 27 (capacidade inicial padrão é 16 + tamanho do texto)

        sb.append(" Bem-vindo ao Java!");
        System.out.println(sb); // Saída: Olá, Mundo! Bem-vindo ao Java!

        System.out.println("Caractere no índice 4: " + sb.charAt(4)); // Saída: o
        
        
        sb.setCharAt(4, 'a');
        System.out.println(sb); // Saída: Olá, Mundo!

        String subTexto = sb.substring(7, 12);
        System.out.println("Substring: " + subTexto); // Saída: Mundo

        int indice = sb.indexOf("Mundo");
        System.out.println("Índice de 'Mundo': " + indice); // Saída: 7
        

            


    }
}
