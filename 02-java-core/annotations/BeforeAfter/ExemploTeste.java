package Anotacoes.BeforeAfter;

public class ExemploTeste {

    // Executa métodos antes ou depois de cada teste.
    @BeforeEach
    public void setup() {
        // código antes de cada teste
    }

    @AfterEach
    public void cleanup() {
        // código depois de cada teste
    }


   /*
    * 
    Executa metodos antes ou depois de todos os testes da classe.
public class ExemploTeste {
    @BeforeAll 
    public static void inicializar() {
        // código executado antes de todos os testes
    }

    @AfterAll
    public static void finalizar() {
        // código executado depois de todos os testes
    }
}


    */

}
