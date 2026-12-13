import java.util.Scanner;

public class Exempl004 {
    public static void main(String[] args) {
        String tex = null;
        validarTexto(tex);
    }

    public static void validarTexto(String texto){
        Scanner tec = new Scanner(System.in);

        System.out.print(" Digite o texto desejado :");
        texto = tec.nextLine();

        if(texto == null || texto.isEmpty()){
           throw new  MinhaExcecaoNaoVerificada("Texto não pode ser vazio ou nulo");
        }else {
            System.out.print(" O texto digitado é " + texto + ".");
        }
    }
}
