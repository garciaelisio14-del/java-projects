public class Conc002 extends  Thread {

    @Override
    public void run() {
        System.out.println(" Olá Thread! ");
    }

    public static void main(String[] args) {
        new Thread(new Conc002()).start();
    }
}
