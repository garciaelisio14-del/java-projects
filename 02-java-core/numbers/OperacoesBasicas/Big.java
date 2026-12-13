package Number.OperacoesBasicas;
import java.math.BigInteger;
import java.math.BigDecimal;


public class Big {
    
    public static void main(String[] args) {
        
        BigInteger numeroMuitoGrande = new BigInteger("12345678901234567890");
        BigDecimal numeroComAltaPrecisao = new BigDecimal("3.14159265358979323846");

        BigInteger soma = numeroMuitoGrande.add(new BigInteger("10"));
        BigDecimal multiplicacao = numeroComAltaPrecisao.multiply(new BigDecimal("2"));

        System.out.println("BigInteger Soma: " + soma);
        System.out.println("BigDecimal Multiplicação: " + multiplicacao);

    }


}
