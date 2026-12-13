package Genericos.generic002;

public class TesteLimitesGenericos {
    public static void main(String[] args) {
        Integer[] inteiros = {1, 2, 3};
        Double[] decimais = {1.5, 2.5, 3.5};

        System.out.println("Soma de inteiros: " + Calculadora.somar(inteiros));
        System.out.println("Soma de decimais: " + Calculadora.somar(decimais));
    }
}
