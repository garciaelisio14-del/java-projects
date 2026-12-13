import java.util.List;
import java.util.Scanner;

public class Funcionario {
    private String nome;
    private Double salario;
    private String email;

    public Funcionario(){}

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getSalario() {
        return salario;
    }
    public void setSalario(Double salario) {
        this.salario = salario;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public static String adicionar(List<Funcionario> funcionarios){
        Scanner teclado = new Scanner(System.in);
        System.out.println("Digite a quantidade de funcionarios que pretende adicionar:");
        int qtd = teclado.nextInt();
        teclado.nextLine();

        if (qtd > 0) {
            for (int i = 0; i < qtd; i++) {
                Funcionario fun = new Funcionario();
                System.out.println(" Digite o nome do funcionario :");
                fun.setNome(teclado.nextLine());
                System.out.println(" Digite o salario do funcionario :");
                fun.setSalario(teclado.nextDouble());
                teclado.nextLine();
                System.out.println(" Digite o email do funcionario :");
                fun.setEmail(teclado.nextLine());
                funcionarios.add(fun);
            }
            return " funcionarios adicionados com sucesso!";
        }else if (qtd == 0) {
            return " Nenhum funcionario adicionado!";
        }
        return " Quantidade inválida de funcionários!";
    }

    public static void listar(List<Funcionario> funcionarios){
        for (Funcionario fun : funcionarios) {
            System.out.println("Nome: " + fun.getNome() + " Salario: " + fun.getSalario() + " Email: " + fun.getEmail());
        }
    }
}
