public class Conc005 {
    private int cont = 0;

    /** Interferencia
    public void increment(){ cont ++;}
    public void decrement(){ cont --;}
    public int value(){ return cont;} **/

    // Metodos de sincronizacao : synchronized methods e synchronized statements.
    public synchronized void increment(){ cont ++;}
    public synchronized void decrement(){ cont --;}
    public synchronized int value(){ return cont;}

    //outra Forma de sincronização
    public void addName( String name){
        int nameCount = 0;
        synchronized (this){
          String  lastName = name;
           nameCount ++;
        }

    }

    public static void main(String[] args) {
        Conc005 conc005 = new Conc005();



    }
}
