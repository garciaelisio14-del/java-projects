public class Conc006 extends Thread{
    private static Runnable Conc006;

    public static void main(String[] args) {
        (new Thread(Conc006)).start();
        
    }
}
