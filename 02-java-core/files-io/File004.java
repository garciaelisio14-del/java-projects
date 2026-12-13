import java.io.*;
import java.util.Scanner;

//Digitalização
public class File004 {
    public static void main(String[] args) throws IOException{
        Scanner s = null;

        try {
            s = new Scanner(new BufferedReader(new FileReader("/home/elisiogarcia/augusto")));
            while (s.hasNext()) {
                System.out.println(s.next());
            }
        }
        finally {
            if (s != null) {
                s.close();
            }
        }

    }
}
