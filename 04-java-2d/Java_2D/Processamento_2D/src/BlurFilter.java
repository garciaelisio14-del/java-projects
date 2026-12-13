import java.awt.image.BufferedImage;
import java.awt.image.BufferedImageOp;
import java.awt.image.ConvolveOp;
import java.awt.image.Kernel;

public class BlurFilter implements Java2DImageFilter{


    @Override
    public BufferedImage processImage(BufferedImage image) {
        float[] matriz = {
                1f/9, 1f/9, 1f/9,
                1f/9, 1f/9, 1f/9,
                1f/9, 1f/9, 1f/9
        };

        BufferedImageOp filtro = new ConvolveOp(new Kernel(3,3,matriz));
        return filtro.filter(image,null);
    }
}
