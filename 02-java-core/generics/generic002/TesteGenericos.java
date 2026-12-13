package Genericos.generic002;


public class TesteGenericos {
    public static void main(String[] args) {
        // Caixa para armazenar um número inteiro
        Caixa<Integer> caixaInt = new Caixa<>();
        caixaInt.setConteudo(42);
        System.out.println("Conteúdo da caixaInt: " + caixaInt.getConteudo());

        // Caixa para armazenar uma string
        Caixa<String> caixaString = new Caixa<>();
        caixaString.setConteudo("Olá, Mundo!");
        System.out.println("Conteúdo da caixaString: " + caixaString.getConteudo());
    }
}

