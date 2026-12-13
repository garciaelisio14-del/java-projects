import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;

public class MyLine extends MyShape{

    @Override
    public void draw(Graphics2D g2D) {
        configureGraphicsContext(g2D);
        Line2D linha = new Line2D.Float(getX1(), getY1(), getX2(), getY2());
        g2D.draw(linha);
    }

    @Override
    public boolean contains(Point2D ponto) {
        return false;
    }
}
