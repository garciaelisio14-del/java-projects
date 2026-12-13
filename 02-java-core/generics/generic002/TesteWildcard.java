package Genericos.generic002;


import java.util.Arrays;
import java.util.List;

public class TesteWildcard {
    public static void main(String[] args) {
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4);
        List<String> palavras = Arrays.asList("Olá", "Mundo");

        System.out.println("Lista de números:");
        Impressora.imprimirLista(numeros);

        System.out.println("Lista de palavras:");
        Impressora.imprimirLista(palavras);
    }
}

