package ao.co.estudos.primeiro_projecto;

import Exercicio_6.Computador;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@SpringBootApplication
@Configuration
@EnableAutoConfiguration
@ComponentScan
public class PrimeiroProjectoApplication {

   /***
	@Bean
	CommandLineRunner executar(Computador computador){
		return args -> computador.ligar();
	} **/

	public static void main(String[] args) {
		SpringApplication.run(PrimeiroProjectoApplication.class, args);

	}

}
