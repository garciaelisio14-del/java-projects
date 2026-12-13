package Number.OperacoesBasicas;

public class Classe_math {

    static double raizQuadrada = Math.sqrt(16);     // 4.0
    static double potencia = Math.pow(2, 3);        // 8.0
    static double seno = Math.sin(Math.toRadians(30)); // 0.5
    static double aleatorio = Math.random() * 10;        // Número aleatório entre 0.0 e 1.0

    public static void main(String[] args) {
        
        System.out.println("Raiz Quadrada: " + raizQuadrada);
        System.out.println("Potência: " + potencia);
        System.out.println("Seno de 30 graus: " + seno);
        System.out.println("Número Aleatório: " + aleatorio);
    }


    
}
