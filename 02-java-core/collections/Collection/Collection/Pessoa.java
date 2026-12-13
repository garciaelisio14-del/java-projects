package Collection;
import java.util.Collection;


public class Pessoa {
    private String nome;
    private Integer idade;

    public Pessoa(){
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public static String imprimir(Collection<Pessoa> nomes){
        if (nomes.isEmpty()) {
            return "Sem pessoas cadastradas";
        }

        for (Pessoa pessoa : nomes){
            System.out.println("Nome: " + pessoa.getNome() + ", Idade: " + pessoa.getIdade());
        }
        return "Lista impressa com sucesso";
    }

}
