import java.awt.image.BufferedImage;
import java.awt.image.BufferedImageOp;
import java.awt.image.ByteLookupTable;
import java.awt.image.LookupOp;

public class InvertFilter implements Java2DImageFilter{
    @Override
    public BufferedImage processImage(BufferedImage image) {
        byte[] tabela = new byte[256];
        for (int i = 0; i < 256; i++) {
            tabela[i] = (byte) (255 - i);
        }
        BufferedImageOp filtro = new LookupOp(new ByteLookupTable(0, tabela),null);
        return filtro.filter(image,null);
    }
}
