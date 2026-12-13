import java.net.URI;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.Paths;

public class File006 {
    public static void main(String[] args) {
        Path path = Paths.get("/home/elisiogarcia/pt/extensions/pai.txt");
        Path path1 = Paths.get("/home/elisiogarcia/pt/extensions/filho.txt");

        Path path2;
        path2 = Path.of("/home/elisiogarcia/pt/extensions/p.txt");
        Path paths = Paths.get(URI.create("file:////home/elisiogarcia/pt/extensions/test.java"));
        Path path4 = FileSystems.getDefault().getPath("/home/elisiogarcia/");


        System.out.println(" Path : " + path + " . ");
        System.out.println(" Path 1 : " + path1 + " . ");
        System.out.println(" Path 2: " + path2 + " . ");
        System.out.println(" Paths : " + paths + " . ");
        System.out.println(" Path4 : " + path4 + " . ");




    }
}
