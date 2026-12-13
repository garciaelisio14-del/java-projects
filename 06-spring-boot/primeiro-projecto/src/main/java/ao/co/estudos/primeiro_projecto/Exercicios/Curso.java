package ao.co.estudos.primeiro_projecto.Exercicios;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "cursos")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome é obrigatório")
    @Size(max = 100, message = "O nome não pode ultrapassar 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nome;

    @Positive(message = "A duracao deve ser maior que zero")
    private int duracao;

    protected Curso(){}

    public Curso(String nome, int duracao){
        this.nome = nome;
        this.duracao = duracao;
    }

    public Long getId(){return id;}
    public String getNome(){return nome;}
    public int getDuracao(){return duracao;}

    public void setNome(String nome) {this.nome = nome;}
    public void setDuracao(int duracao) {this.duracao = duracao;}
}
