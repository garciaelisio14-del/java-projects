package Anotacoes.Entity;

//import javax.persistence.Entity;
//import javax.persistence.Id;

@Entity //  usada para definir uma classe como uma entidade persistente. Isso significa que a classe será mapeada para uma tabela no banco de dados.
public class Produto {
    @Id
    private Long id;
    private String nome;
    private Double preco;

    // Getters e setters
}
