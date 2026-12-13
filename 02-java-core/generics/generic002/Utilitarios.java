package Genericos.generic002;

public class Utilitarios {
    // Método genérico que imprime um array de qualquer tipo
    public static <T> void imprimirArray(T[] array) {
        for (T elemento : array) {
            System.out.print(elemento + " ");
        }
        System.out.println();
    }
}

