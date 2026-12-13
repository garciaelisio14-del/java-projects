import java.awt.*;
import java.awt.geom.*;
import javax.swing.*;

public class ExPainelArte extends JFrame{
    public ExPainelArte(){
        super("Exercicio Prático!");
    }

    @Override
    public void paint(Graphics g){
        super.paint(g);
        Graphics2D g2d = (Graphics2D) g;

        g2d.setPaint(Color.yellow);
        g2d.fill(new Rectangle(120,30,80,80));

        g2d.setPaint(Color.black);
        g2d.setStroke(new BasicStroke(5.0f));
        g2d.draw(new Ellipse2D.Double(20,30,80,80));

        g2d.setPaint(Color.GRAY);
        g2d.setStroke(new BasicStroke(3.0f));
        g2d.draw(new Line2D.Double(220, 30,300,110));
        g2d.draw(new Line2D.Double(220, 110,300,30));

    }

    static void main(String[] args) {
        ExPainelArte app = new ExPainelArte();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        app.setSize(500,250);
        app.setVisible(true);
    }
}
