package Genericos.generic002;


// Implementação da interface genérica
public class Soma implements Operacao<Integer> {
    @Override
    public Integer executar(Integer a, Integer b) {
        return a + b;
    }
}
