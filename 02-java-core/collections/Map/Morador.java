import java.util.Map;
import java.util.Scanner;

public class Morador {
    private Integer codigoPostal;
    private String nomeMorador;

    public Morador(){}

    public Integer getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(Integer codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public String getNomeMorador() {
        return nomeMorador;
    }

    public void setNomeMorador(String nomeMorador) {
        this.nomeMorador = nomeMorador;
    }

    public static void adicionarMorador(Map<String, Morador> moradores){
        Scanner tec = new Scanner(System.in);
        System.out.println(" Pretendes adicionar quantos moradores ? : ");
        int qtd = tec.nextInt();
        tec.nextLine();

        if (qtd <= 0) {
            System.out.println(" Não é possivel adicionar nenhum morador ! ");
        } else if (qtd > 0) {
                for (int i = 0; i < qtd; i++) {
                    Morador morador = new Morador();

                System.out.println(" Digite o numero do codigo postal do morador " + (i + 1) + " : ");
                morador.setCodigoPostal(tec.nextInt());
                tec.nextLine();
                System.out.println(" Digite o nome do morador " + (i + 1) + " : ");
                morador.setNomeMorador(tec.nextLine());
                moradores.put(morador.getCodigoPostal().toString(), morador);
            }

        }


    }

    public static void imprimirMoradores(Map<String, Morador> moradores){
        for (Map.Entry<String, Morador> morador : moradores.entrySet()) {
            System.out.println("O codigo Postal " +  morador.getKey() + " pertence ao morador " + morador.getValue().getNomeMorador());
        }
    }

}
