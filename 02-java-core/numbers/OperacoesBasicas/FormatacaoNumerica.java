package Number.OperacoesBasicas;

import java.text.DecimalFormat;
import java.util.Random;

public class FormatacaoNumerica {
    public static void main(String[] args) {
        double valor = 12345.6789;
        
        DecimalFormat df = new DecimalFormat("#,####.00");
        String valorFormatado = df.format(valor);

        System.out.println("Valor formatado: " + valorFormatado); // Saída: 12,345.68

        

        String formatado = String.format("%,.2f", valor);  // Formata com duas casas decimais e separador de milhar
        System.out.println("Valor formatado1: " + formatado); // Saída: 1,234.57


        double aleatorio = Math.random();  // Gera um número aleatório entre 0.0 e 1.0
        int aleatorioEntre0e100 = (int) (aleatorio * 100); // Entre 0 e 100

        System.out.println("Número aleatório entre 0 e 1: " + aleatorio);
        System.out.println("Número aleatório entre 0 e 100: " + aleatorioEntre0e100);

        Random random = new Random();
        int aleatorioEntre1e50 = random.nextInt(50) + 1; // Entre 1 e 50

        System.out.println("Número aleatório entre 1 e 50: " + aleatorioEntre1e50);

        System.out.println("--------------------------------");
        Integer numero = 42;

        System.out.println("byteValue: " + numero.byteValue());
        System.out.println("shortValue: " + numero.shortValue());
        System.out.println("intValue: " + numero.intValue());
        System.out.println("longValue: " + numero.longValue());
        System.out.println("floatValue: " + numero.floatValue());
        System.out.println("doubleValue: " + numero.doubleValue());



    }
}

