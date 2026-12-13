package Genericos.generic002;

public class Calculadora {
    // Método genérico que soma os elementos de uma lista
    public static <T extends Number> double somar(T[] numeros) {
        double soma = 0.0;
        for (T numero : numeros) {
            soma += numero.doubleValue();
        }
        return soma;
    }
}



