import java.nio.file.Path;
import java.nio.file.Paths;

//Unindo dois caminhos
//Criando um novo directorio entre dois caminhos
public class File009 {
    public static void main(String[] args) {
       /** Path p1 = Paths.get("/home/elisiogarcia/GNS3/images/IOS ");
        System.out.format(" %s%n ",p1.resolve("elisio.txt"));
        Paths.get("foo").resolve("/home/elisiogarcia/GNS3/images"); **/

        Path ant = Paths.get("/home/elisiogarcia/GNS3/images/IOS");
        Path nov = Paths.get("/home/elisiogarcia/");
        //Path bas = nov.relativize(ant);
        System.out.format("/home/elisiogarcia/%s" , nov.relativize(ant));

    }
}
