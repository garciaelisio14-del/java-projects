import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class Amb001 {
    public static void main(String[] args) throws IOException {


        Properties defaultProps = new Properties();
        FileInputStream in = new FileInputStream("elisio.txt");
        defaultProps.load(in);
        in.close();



        FileOutputStream out = new FileOutputStream("elisio.txt");
        defaultProps.store(out, "---No Comment---");
        out.close();



    }
}
