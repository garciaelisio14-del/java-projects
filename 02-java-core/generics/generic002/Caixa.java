package Genericos.generic002;

// Classe genérica com um tipo T
public class Caixa<T> {
    private T conteudo;

    // Método para definir o conteúdo
    public void setConteudo(T conteudo) {
        this.conteudo = conteudo;
    }

    // Método para obter o conteúdo
    public T getConteudo() {
        return conteudo;
    }
}
