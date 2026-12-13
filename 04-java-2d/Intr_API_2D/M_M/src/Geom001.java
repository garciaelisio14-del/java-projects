import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

public class Geom001 extends JFrame
{
    public Geom001(){super("Introdução aos Gráficos!");}

    @Override
    public void paint(Graphics g){
        super.paint(g);
        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Insets in = getInsets();
        g2.translate(in.left, in.top);

        g2.setStroke(new BasicStroke(2f));
        g2.setColor(Color.DARK_GRAY);
        g2.draw(new Line2D.Float(20,20,160,60));


        QuadCurve2D qd = new QuadCurve2D.Float();
        qd.setCurve(20,220,100,100,180,220);
        g2.setColor(Color.BLUE);
        g2.draw(qd);

        CubicCurve2D c = new CubicCurve2D.Double();
        c.setCurve(220,80,260,20,330,180,370,80);
        g2.setColor(Color.RED);
        g2.draw(c);

        g2.draw(new RoundRectangle2D.Double(200,160,70,35,60,30));
        g2.setPaint(Color.yellow);

        g2.draw(new Ellipse2D.Double(240,200,50,40));
        g2.setPaint(Color.green);

        g2.draw(new Arc2D.Double(300, 250,50,45,90,135,Arc2D.OPEN));
    }

    static void main() {
        Geom001 app = new Geom001();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        app.setSize(700,350);
        app.setVisible(true);

    }
}
