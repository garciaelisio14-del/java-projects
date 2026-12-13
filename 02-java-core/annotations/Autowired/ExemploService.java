package Anotacoes.Autowired;

//import org.springframework.beans.factory.annotation.Autowired;

public class ExemploService {
    @Autowired // Usada para injetar automaticamente uma dependência.
    private ExemploRepository exemploRepository;
}
