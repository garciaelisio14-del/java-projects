import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.io.IOException;

public class File003 {
    public static void main(String[] args) throws IOException{
        BufferedReader in = null;
        PrintWriter out = null;

        try{
            in = new BufferedReader(new FileReader("elisio.txt"));
            out = new PrintWriter( new FileWriter("elisio.txt"));

            String l;
            while (null != (l = in.readLine())){
                out.write(l);
            }
        }
        finally {
            if (in != null) {
                in.close();
            }
            if (out != null) {
                out.close();
            }
        }

    }
}