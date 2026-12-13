import java.util.Scanner;

public class testeEnum{
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
    
        System.out.println("Digite o nome da marca (exemplo: IPHONE, SAMSUNG, HUAWEI, ITEL):");
        String escolha = entrada.next().toUpperCase(); // Converte para maiúsculas
    
        try {
            Telefone telefone = Telefone.valueOf(escolha);
            System.out.println(telefone + " tem " + telefone.getValor() + " de valor.");
        } catch (IllegalArgumentException e) {
            System.out.println("Marca inválida! Verifique se digitou corretamente.");
        }
    
        entrada.close();
    }
}
    
       
    //Telefone iphone = Telefone.IPhone;
    //System.out.println(" Nome da marca e " + iphone.name());


    /* 
    
    for(Telefone telefone : Telefone.values()){
        System.out.println(" As marcas dos telefones sao" + telefone.name());

    }
    
    */ 
   