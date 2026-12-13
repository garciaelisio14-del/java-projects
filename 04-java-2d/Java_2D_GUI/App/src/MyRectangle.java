import java.awt.*;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

public class MyRectangle extends MyShape{

    @Override
    public void draw(Graphics2D g2D) {
        configureGraphicsContext(g2D);

        int largura = Math.abs(getX2() - getX1());
        int altura = Math.abs(getY2() - getY1());
        Rectangle2D retangulo = new Rectangle2D.Double(getX1(), getY1(), largura, altura);

        if (isPreenchido()) {
            g2D.fill(retangulo);
        }else{
            g2D.draw(retangulo);
        }
    }

    @Override
    public boolean contains(Point2D ponto) {
        return false;
    }
}
