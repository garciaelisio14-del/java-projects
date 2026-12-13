package Exercicio_10;

import org.springframework.stereotype.Component;

@Component
public class Impressora {

    private final Documento documento;

    public Impressora(Documento documento){this.documento = documento;}

    public String imprimir(){
        return ":" + documento.mostrarConteudo();
    }

}

