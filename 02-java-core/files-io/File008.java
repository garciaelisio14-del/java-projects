import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class File008 {
    public static void main(String[] args) {
        /***
        if (args.length < 1) {
            System.out.println("Usage : FileTest File");
            System.exit(-1);
        }
        Path in = Paths.get("/home/elisiogarcia/GNS3/images/IOS");
        Path full = in.toAbsolutePath(); ***/

        try {
            Path fp = Paths.get("/home/elisiogarcia/GNS3/images/IOS");
            fp.toRealPath(LinkOption.valueOf("/home/elisiogarcia/GNS3/images/IOS"));
            System.out.format(" %s : Não existe " + " tal arquivo ou diretório %n " ,fp);
        } catch (NoSuchFileException x ){
            System.out.format(" %s%n ",x);
        } catch (IOException e) {
            throw new RuntimeException(" Arquivo ou diretorio não existe! " + e.getMessage());
        }
    }
}
