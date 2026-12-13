import java.util.Scanner;

public class Exmpl002 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        try{
            System.out.println(" Digite o divisor : ");
            double divisor = teclado.nextDouble();

            System.out.println(" Digite o dividendo : ");
            double dividendo = teclado.nextDouble();

                if ( dividendo == 0 ){
                    throw new MinhaExcecao(" O valor deve ser diferente que zero ");
                }else {
                    System.out.println(" O resultado da operacao : " + ( divisor/dividendo));
                }
      }catch (MinhaExcecao e){
           System.out.println(e.getMessage());
      } finally {
            System.out.print("Ok!");
        }
    }
}
