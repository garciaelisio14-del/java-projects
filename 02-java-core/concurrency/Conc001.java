public class Conc001 implements Runnable {


    @Override
    public void run() {
        System.out.println("Olá mundo!");
    }

    public static void main( String[] args){
        (new Thread( new Conc001())).start();
    }
}
