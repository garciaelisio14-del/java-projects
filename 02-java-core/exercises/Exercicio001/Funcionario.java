import java.util.*;

public class Funcionario {
    private   String nome;
    private String sobreNome;
    protected Integer horasTrabalhadas;
    protected Double valorPorHora;

    Funcionario(){
        this.nome = nome;
        this.sobreNome = sobreNome;
        this.horasTrabalhadas = horasTrabalhadas;
        this.valorPorHora = valorPorHora;

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSobreNome() {
        return sobreNome;
    }

    public void setSobreNome(String sobreNome) {
        this.sobreNome = sobreNome;
    }

    public Integer getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public void setHorasTrabalhadas(Integer horasTrabalhadas) {
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public Double getValorPorHora() {
        return valorPorHora;
    }

    public void setValorPorHora(Double valorPorHora) {
        this.valorPorHora = valorPorHora;
    }

   public void nomeCompleto(){
        Scanner entrada = new Scanner(System.in);
        System.out.println(" Digite o primeiro nome :");
        setNome(entrada.nextLine());

        System.out.println("Digite o seu sobrenome :");
        setSobreNome(entrada.nextLine());

        System.out.println(" O seu nome completo é " + getNome() + "" +getSobreNome());
   }

   public void calcularSalario(){
       Scanner entrada = new Scanner(System.in);
       System.out.println(" Digite o número de  horas trabalhadas :");
       setHorasTrabalhadas(entrada.nextInt());

       System.out.println(" Digite o número de valor por hora:");
       setValorPorHora(entrada.nextDouble());
       double salario = getHorasTrabalhadas() * getValorPorHora();

       System.out.println(" A hora trabalhada é de " + getHorasTrabalhadas() + " o valor da hora " + getValorPorHora() + " e o seu salário é " + salario + " kz." );
   }

   public void incrementarHoras( Integer horas ){
       horas = 0;
       Scanner entrada = new Scanner(System.in);

       System.out.println(" Digite o número de  horas trabalhadas :");
       setHorasTrabalhadas(entrada.nextInt());

       for (int i = 0; i <= 0 ; i++) {
            horas += getHorasTrabalhadas();
       }
       System.out.print(" O número de horas trabalhadas é " + horas + " . ");
   }
}
