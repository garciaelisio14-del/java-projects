package ao.co.estudos.primeiro_projecto.Exercicios;


import jakarta.persistence.*;

@Entity
public class Estudante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    private String email;
    private int idade;

    protected Estudante(){}
    public Estudante(String nome, String email, int idade){
        this.nome = nome;
        this.email = email;
        this.idade = idade;
    }

    public Long getId(){return id;}
    public String getNome(){return nome;}
    public String getEmail(){return email;}
    public int getIdade(){return idade;}
}
