package Genericos.generic002;

public class TesteMetodoGenerico {
    public static void main(String[] args) {
        Integer[] numeros = {1, 2, 3, 4, 5};
        String[] palavras = {"Java", "é", "incrível"};

        System.out.println("Array de números:");
        Utilitarios.imprimirArray(numeros);

        System.out.println("Array de palavras:");
        Utilitarios.imprimirArray(palavras);
    }
}

