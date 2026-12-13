import java.io.*;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;
import static java.nio.file.StandardCopyOption.*;

public class File012 {
    public static void main(String[] args) throws IOException {
        Scanner tec = new Scanner(System.in);
        Path file = Path.of("elisio.txt");

        /** Lendo todos os bytes ou linhas de um arquivo;
        byte[] fileArray;
        fileArray = Files.readAllBytes(file);
        System.out.println(fileArray); **/

        /** Escrevendo todos os bytes ou linhas em um arquivo (gravação)
        byte[] buf = Files.readAllBytes(file);
        System.out.println(Files.write(file, buf)); **/

        /** Lendo um arquivo usando e/s de fluxo em buffer
        Charset chs = Charset.forName("US-ASCII");
        try(BufferedReader reader = Files.newBufferedReader(file,chs)){
            String line = null;
            while (( line = reader.readLine()) !=null){
                System.out.println(line);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        } **/

        /**Escrevendo um arquivo usando E/s de fluxo em buffer
        Charset st = Charset.forName("US-ASCII");
        String s = tec.nextLine();
        try (BufferedWriter writer = Files.newBufferedWriter(file,st)){
            writer.write(s,0,s.length());
            System.out.println(writer);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }  **/

        /** Lendo Um arquivo usando o InputStream_BufferedReader
        try  (InputStream in = Files.newInputStream(file)){
            BufferedReader read = new BufferedReader( new InputStreamReader(in));
            String line = null;
            while(( line = read.readLine()) != null){
                System.out.println(line);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        } **/

        String s = tec.nextLine();
        byte[] data = s.getBytes();
        try (OutputStream out = new BufferedOutputStream(Files.newOutputStream(file))) {
            out.write(data,0, data.length);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
