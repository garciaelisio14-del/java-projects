package Exercicio_6;

import org.springframework.stereotype.Component;

@Component
public class Computador {

    private final Processador processador;

    public Computador(Processador processador){
        this.processador = processador;
    }

    public void ligar(){
        processador.processar();
    }
}
