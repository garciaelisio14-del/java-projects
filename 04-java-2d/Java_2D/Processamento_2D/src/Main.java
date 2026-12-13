import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Main {
    static void main(String[] args) {
        try {
            BufferedImage imagemOriginal = ImageIO.read(new File("ccnproute.png"));

            Java2DImageFilter filtroInvert = new InvertFilter();
            BufferedImage imagemInvertida = filtroInvert.processImage(imagemOriginal);
            ImageIO.write(imagemInvertida, "jpg", new File("shutterstock_1193397784-scaled.jpg") );

            System.out.println("Filtros aplicados com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao ler ou escrever a imagem: " + e.getMessage());
        }
    }
}