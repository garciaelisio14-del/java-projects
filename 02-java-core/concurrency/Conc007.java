import java.util.concurrent.ThreadLocalRandom;

public class Conc007 {
    public static void main(String[] args) {

        int num = ThreadLocalRandom.current().nextInt(0, 100);
        System.out.println(" Número aleatório gerado : " + num + " .");


    }
}
