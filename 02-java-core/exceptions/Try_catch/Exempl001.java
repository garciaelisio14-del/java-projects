import java.util.*;
import java.util.Scanner;

public class Exempl001 {
    public static void main(String[] args) throws InputMismatchException {

        Scanner teclado = new Scanner(System.in);

        try {
            System.err.println(" Digite o primeiro numero :");
            double num1 = teclado.nextDouble();

            System.err.println(" Digite o segundo numero :");
            double num2 = teclado.nextDouble();

            System.err.print(" O resultado da operação é " + (num1+num2));
        }catch (InputMismatchException ex){
            System.out.format(" Lançamento da excecao " + ex + " ---- " + ex.getMessage());
            //ex.printStackTrace();
        }


    }
}
