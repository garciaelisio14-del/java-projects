import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;

public class Geom003 extends JFrame {
    public Geom003(){super("Primitivas Gráficas de Traçado e Prenchimento");}

    @Override
    public void paint(Graphics g){
        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Insets insets = getInsets();
        g2.translate(insets.left, insets.top);

        final  float dash1[] = {10.0f};
        final BasicStroke dashed = new BasicStroke(1.0f, BasicStroke.CAP_BUTT,BasicStroke.JOIN_BEVEL,10.0f,dash1,0.0f);

        g2.setStroke(dashed);
        g2.draw(new RoundRectangle2D.Double(180, 120, 40,30,10,10));
        g2.setStroke(dashed);

        GradientPaint rd = new GradientPaint(10,10,Color.RED,100,10,Color.white);
        g2.setPaint(rd);
        g2.fill(new Ellipse2D.Double(10,40,100,50));
    }

    static void main() {
        Geom003 app = new Geom003();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE );
        app.setVisible(true);
        app.setSize(400,350);
    }
}
