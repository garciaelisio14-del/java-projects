import java.util.List;
import java.util.Scanner;

public class Pessoa {
    private Integer idade;
    private String nome;
    private String sexo;

    public Pessoa(){}

    public Integer getIdade() {
        return idade;
    }

    public String getNome() {
        return nome;
    }

    public String getSexo() {
        return sexo;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String toString() {
        return getNome() + " " + getIdade() + " " + getSexo();
    }

    public static void adicinar(List<Pessoa> pessoas) {
        Scanner scan = new Scanner(System.in);
        System.out.println(" Digite a quantidade de pessoas que pretende cadastrar :");
        int qtd = scan.nextInt();
        scan.nextLine();

        if (qtd < 0){
            System.out.println(" Não é possivel fazer o cadastrro !");
        }else {
            for (int i = 0; i < qtd; i++) {
                Pessoa pessoa = new Pessoa();
                System.out.println(" Digite o nome da " + (i+1) + " pessoa ");
                pessoa.setNome(scan.nextLine());

                System.out.println(" Digite a idade da " + (i+1) + " pessoa ");
                pessoa.setIdade(scan.nextInt());
                scan.nextLine();

                System.out.println(" Digite o sexo da " + (i+1) + " pessoa ");
                pessoa.setSexo(scan.nextLine());
                pessoas.add(pessoa);

            }
        }
    }
}
