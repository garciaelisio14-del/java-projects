import java.util.Scanner;

public class Teste001 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Figuras forma = new Figuras();

        System.out.println("Qual das operações deseja calcular? (1- Círculo, 2- Triângulo)");
        int escolha = entrada.nextInt();

        switch (escolha) {
            case 1:
                Figuras.Circulo novoCirculo = forma.new Circulo(0);
                System.out.print("Digite o raio do círculo: ");
                novoCirculo.setRaio(entrada.nextFloat());

                System.out.println("Área do círculo: " + novoCirculo.calcularArea());
                System.out.println("Perímetro do círculo: " + novoCirculo.calcularPerimetro());
                break;

            case 2:
                Figuras.Triangulo nTriangulo = forma.new Triangulo(0, 0);
                System.out.print("Digite o lado 1 do triângulo: ");
                nTriangulo.setLado1(entrada.nextFloat());
                System.out.print("Digite o lado 2 do triângulo: ");
                nTriangulo.setLado2(entrada.nextFloat());

                System.out.println("Área do triângulo: " + nTriangulo.calcularArea());
                System.out.println("Perímetro do triângulo: " + nTriangulo.calcularPerimetro());
                break;

            default:
                System.out.println("Opção inválida!");
                break;
        }

        entrada.close();
    }
}
