import java.awt.*;
import java.awt.geom.*;
import javax.swing.*;

public class Formas extends JFrame{
    public Formas(){
        super("Teste de Formas 2D");
    }

    @Override
    public void paint(Graphics g){
        super.paint(g);
        Graphics2D g2d = (Graphics2D)g;

        g2d.setPaint(Color.blue);
        g2d.fill(new Ellipse2D.Double(20,30,80,80));

        g2d.setPaint(Color.red);
        g2d.setStroke(new BasicStroke(8.0f));
        g2d.draw(new Rectangle2D.Double(120, 30,80, 80));

        g2d.setPaint(Color.green);
        g2d.draw(new Line2D.Double(220, 30, 300,110));
    }

    static void main(String[] args) {
        Formas app = new Formas();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        app.setSize(400, 200);
        app.setVisible(true);
    }
}
