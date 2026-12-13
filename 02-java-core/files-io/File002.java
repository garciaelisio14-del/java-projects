import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class File002 {
    public static void main(String[] args) throws IOException {
        FileReader inputStream = null;
        FileWriter outStream = null;

        try {
            inputStream = new FileReader("elisio.txt");
            outStream = new FileWriter("garcia.txt");

            int c;
            System.out.println("Conteúdo do arquivo elisio.txt:");

            while ((c = inputStream.read()) != -1) {
                System.out.print((char) c);
                outStream.write(c);
            }
            System.out.println("\n\nArquivo garcia.txt criado com sucesso!" );

        } finally {
            if (inputStream != null) {
                inputStream.close();
            }
            if (outStream != null) {
                outStream.close();
            }
        }
    }
}
