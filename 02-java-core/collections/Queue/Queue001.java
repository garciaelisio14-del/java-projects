import java.util.LinkedList;
import java.util.Queue;

public class Queue001 {
    public static void main(String[] args) throws InterruptedException {
        int time = Integer.parseInt(args[0]);
        Queue<Integer> fils = new LinkedList<>();

        for (int i = time; i >= 0 ; i--) {
            fils.add(i);
            while (!fils.isEmpty()){
                System.out.println(fils.remove());
                Thread.sleep(1000);
            }
        }

    }
}
