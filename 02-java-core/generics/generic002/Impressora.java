package Genericos.generic002;

import java.util.List;

public class Impressora {
    // Método que imprime qualquer lista
    public static void imprimirLista(List<?> lista) {
        for (Object item : lista) {
            System.out.println(item);
        }
    }
}

