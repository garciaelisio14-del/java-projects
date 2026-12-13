package ao.co.estudos.primeiro_projecto;

import Exercicio_6.Processador;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Configuracao {

    @Bean
    public Processador processador(){
        return new Processador();
    }
}
