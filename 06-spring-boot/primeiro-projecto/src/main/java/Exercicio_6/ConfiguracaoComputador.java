package Exercicio_6;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfiguracaoComputador {

    @Bean
    public Processador processador(){
        return new Processador();
    }
}
