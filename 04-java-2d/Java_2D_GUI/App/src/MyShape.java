import java.awt.*;
import java.awt.geom.Point2D;

public abstract class MyShape {
    private int x1, y1, x2, y2;
    private Color cor = Color.black;
    private boolean preenchido;

    public int getX1() { return x1;}
    public int getX2() { return x2;}
    public int getY1() { return y1;}
    public int getY2() { return y2;}

    public void setPoint1(int x, int y){
        this.x1 = x;
        this.y1 = y;
    }

    public void setPoint2(int x, int y){
        this.x2 = x;
        this.y2 = y;
    }

    public Color getCor(){ return cor; }
    public void setCor(Color cor) { this.cor = cor; }

    public boolean isPreenchido() {return preenchido;}

    public void setPreenchido(boolean preenchido) {this.preenchido = preenchido;}

    public abstract void draw(Graphics2D g2D);
    protected void configureGraphicsContext(Graphics2D g2D){
        g2D.setPaint(getCor());
        g2D.setStroke(new BasicStroke(2.0f));
    }

    public abstract boolean contains(Point2D ponto);
}
