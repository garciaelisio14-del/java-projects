import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Point2D;

public class MyOval extends MyShape{
    @Override
    public void draw(Graphics2D g2D) {
        configureGraphicsContext(g2D);
        Shape forma = new Ellipse2D.Float(getX1(), getY1(), getX2(), getY2());

        if (isPreenchido()) {
            g2D.fill(forma);
        }else {
            g2D.draw(forma);
        }
    }

    @Override
    public boolean contains(Point2D ponto){
        Ellipse2D.Float elipse = new Ellipse2D.Float(getX1(), getY1(), getX2(), getY2());
        return elipse.contains(ponto);
    }
}
