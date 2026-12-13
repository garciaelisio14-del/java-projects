package Number.OperacoesBasicas;


public class Operacoes {
    static int a = 15;
    static int b = 4;

    static int soma = a + b;         // 19
    static int subtracao = a - b;    // 11
    static int multiplicacao = a * b; // 60
    static int divisao = a / b;       // 3 (divisão inteira)
    static int resto = a % b;         // 3 (módulo)

    public static void main(String[] args) {
        
        System.out.println("Soma: " + soma);
        System.out.println("Subtração: " + subtracao);
        System.out.println("Multiplicação: " + multiplicacao);
        System.out.println("Divisão: " + divisao);
        System.out.println("Resto: " + resto);

    }

}
