package Anotacoes;

import java.lang.reflect.Method;

public class Exemplo {
    @MinhaAnotacao(valor = "Executando anotação")
    public void metodoAnotado() {
        System.out.println("Método anotado");
    }

    public static void main(String[] args) throws Exception {
        Exemplo exemplo = new Exemplo();
        Method metodo = exemplo.getClass().getMethod("metodoAnotado");

        if (metodo.isAnnotationPresent(MinhaAnotacao.class)) {
            MinhaAnotacao anotacao = metodo.getAnnotation(MinhaAnotacao.class);
            System.out.println("Valor da anotação: " + anotacao.valor());
            exemplo.metodoAnotado();
        }
    }
}
