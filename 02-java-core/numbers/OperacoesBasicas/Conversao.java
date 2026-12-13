package Number.OperacoesBasicas;

public class Conversao {
    
    static double numDouble = 9.7;
    static int numInteiro = (int) numDouble;  // Converte para 9, truncando a parte decimal 

    static int num = 100;
    static double numConvertido = num; // Conversão automática para 100.0

    public static void main(String[] args) {
        
        System.out.println("Número convertido para int: " + numInteiro);
        System.out.println("Número convertido para double: " + numConvertido);

    }
}
