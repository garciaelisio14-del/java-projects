package Genericos.generic002;


public class TesteInterfaceGenerica {
    public static void main(String[] args) {
        Operacao<Integer> soma = new Soma();
        System.out.println("Resultado da soma: " + soma.executar(10, 20));
    }
}

