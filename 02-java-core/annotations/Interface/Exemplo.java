package Anotacoes.Interface;

public class Exemplo {
    @MeuAnnotation(valor = "teste")
    public void metodoAnotado() {
        System.out.println("Método com anotação personalizada.");
    }
}
