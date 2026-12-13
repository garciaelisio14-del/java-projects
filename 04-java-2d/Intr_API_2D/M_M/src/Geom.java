import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

public class Geom extends JFrame {

    public Geom(){
        super("Formas");
    }

    @Override
    public void paint(Graphics g){
        super.paint(g);
        Graphics2D g2 = (Graphics2D) g;

        g2.draw(new Line2D.Double(0,0,190,80));
        g2.setColor(Color.BLUE);

        g2.draw(new Rectangle2D.Double(20,20,120,80));
        g2.setColor(Color.CYAN);
        g2.fill(new Ellipse2D.Double(80,80,80,20));

        g2.draw(new QuadCurve2D.Double(30,30,50,50,25,25));
        g2.setColor(Color.orange);

    }

    static void main() {
        Geom ap = new Geom();
        ap.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ap.setVisible(true);
        ap.setSize(400,150);
    }
}