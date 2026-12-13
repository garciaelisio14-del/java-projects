import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Amb002 {
    public static void main(String[] args) throws IOException {
        FileInputStream prop = new FileInputStream("elisio.txt");
        Properties pro = new Properties(System.getProperties());

        pro.load(prop);
        System.setProperties(pro);
        System.getProperties().list(System.out);

    }
}
