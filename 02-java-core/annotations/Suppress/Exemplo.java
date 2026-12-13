package Anotacoes.Suppress;

public class Exemplo {


    public static void main(String[] args) {
        Exemplo exemplo = new Exemplo();
        exemplo.metodo();
    }
    @SuppressWarnings("unchecked")// Indica avisos especificos do compilador devem ser suprimidos
    public void metodo() {
        // código que gera warnings
    }
}
