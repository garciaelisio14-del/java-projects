import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.Set;

public class File013 {
    public static void main(String[] args) throws IOException {

        /** Criando Um Arquivo regular
        try{
            Path temp = Files.createTempFile(null, ".myAPP");
            System.out.format(" Ficheiro criado %s%n ",temp);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } **/

        /** Listando os directorios raiz de um sistema de arquivos;
        Iterable <Path> dir2 = FileSystems.getDefault().getRootDirectories();
        for (Path name : dir2){System.out.println(name);} **/

        Path dir = Paths.get("/home/elisiogarcia/Documentos/SE/File");
        Files.createDirectory(dir);
        Set<PosixFilePermission> perms = PosixFilePermissions.fromString("rwxr-x---");
        FileAttribute <Set<PosixFilePermission>> atr = PosixFilePermissions.asFileAttribute(perms);
        Files.createDirectory(dir,atr);

    }
}
