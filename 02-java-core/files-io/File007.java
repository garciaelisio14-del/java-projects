import javax.swing.*;
import java.nio.file.Path;
import java.nio.file.Paths;


public class File007 {
    public static void main(String[] args) {
        Path path1 = Paths.get("/home/elisiogarcia/GNS3/images/IOS");

        //JOptionPane.showMessageDialog(null, "Path: " + path1.toString(), "Informação do Caminho", JOptionPane.INFORMATION_MESSAGE);
        System.out.println(" Caminho : " + path1.toString());
        System.out.println(" Ficheiro do Sistema : " + path1.getFileSystem());
        System.out.println(" Nome do Ficheiro  : " + path1.getFileName());
        System.out.println(" Nome : " + path1.getName(0));
        System.out.println(" Contagem do caminho : " + path1.getNameCount());
        System.out.println(" Directorio Pai :" + path1.getParent());
        System.out.println(" Directorio raiz : " + path1.getRoot());
        System.out.println(" subCaminho : " + path1.subpath(0,2));

        // Converter um caminho para um link de um navegador
        System.out.println(" Converter : " + path1.toUri());
       // System.out.println(" Caminho Absoluto : " + path1.toAbsolutePath());
    }
}

