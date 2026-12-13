package ao.co.estudos.primeiro_projecto.Exercicios;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OlaController {

    @GetMapping("/api/ola")
    public String Ola(){
        return "Olá! Estou a aprender Spring Boot.";
    }

    @GetMapping("/api/sobre")
    public String sobre(){
        return "Esta é a minha primeira API REST em Java.";
    }

}
