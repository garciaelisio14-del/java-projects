import java.io.IOException;
import java.lang.reflect.Executable;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;

public class File010 {
    public static void main(String[] args) throws IOException {


        Path path = Paths.get("/home/elisiogarcia/vmware/Eve-ng/mksSandbox");
        Path outherPath = Paths.get("/home/elisiogarcia/vmware/Kali-Linux/mksSandbox");
        /*** Comparando dois caminhos;
        Path ben = Paths.get("/home");
        Path end = Paths.get("foo");

        if (path.equals(outherPath)) {
            System.out.println(" Os caminhos do directorios são iguais");
        } else if (path.startsWith(ben)) {
            System.out.println(" O começo do directorio são iguais.");
        } else if (path.endsWith(end)) {
            System.out.println(" O termino do directorio não são iguais.");
        } ***/

        /** Iteracao com o for e comparacao
        for ( Path name : path){
            System.out.println(" Iteração do caminho." + name);
        }
        System.err.print(" Comparacão dos caminhos : " + path.compareTo(outherPath) + " ! "); **/


       // System.err.println(Files.move(path,outherPath));

        /** Verificando a existencia ou inexistencia de um arquivo ou directorio
        System.out.println( " O ficheiro ou o directorio existe ?"+ Files.exists(path));
        System.out.println( " O ficheiro ou o directorio não existe ?"+ Files.notExists(outherPath)); **/

        /** Verificando a acessiblidade de um arquivo ou directorio.
        System.out.println(Files.isRegularFile(path));
        System.out.println(Files.isReadable(outherPath));
        System.out.println(Files.isWritable(path));
        System.out.println(Files.isExecutable(path)); **/

        /** Verificando dois caminhos localizam o mesmo arquivo
        if (Files.isSameFile(path,outherPath)) {
            System.out.println(" OKay !");
        }else{
            System.out.println(" Is not okay !");
        } **/

        /**Excluindo Um arquivo ou directorio
        try {
            Files.delete(path);
            Files.deleteIfExists(outherPath);
        } catch (NoSuchFileException e){
            System.err.format(" %s Directorio ou arquivo não existe %n" , path);
        }catch (DirectoryNotEmptyException e){
            System.err.format(" %s Vazia %n ",outherPath );
        }catch (IOException e) {
            throw new RuntimeException(" Erro ao excluir o arquivo " + e);
        } **/

        /** Gereciando metadados - Atributos basicos de arquivo.
        BasicFileAttributes attr = Files.readAttributes(path, BasicFileAttributes.class);
        System.out.println(attr.creationTime());
        System.out.println(attr.lastAccessTime());
        System.out.println(attr.lastModifiedTime()); **/






    }
}
