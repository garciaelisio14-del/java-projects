import java.util.Scanner;

public class Exempl003 { // Excecao Verificada;
    public static void main(String[] args) {
        try{
            int num = 0;
            validarNumero(num);
        }catch (MinhaExcecao0 ex){
            System.out.print(ex);
        }
    }

    public static void validarNumero(int numero) throws MinhaExcecao0{
        Scanner tec = new Scanner(System.in);

        System.out.print(" O digite um valor : ");
        numero = tec.nextInt();

        if( numero < 0){
            throw new MinhaExcecao0(" Numero invalido fornecido",404);
        }else{
            System.out.print(" Numero valido fornecido " + numero);
        }
    }
}
