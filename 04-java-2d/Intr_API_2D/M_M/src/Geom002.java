import javax.swing.*;
import java.awt.*;
import java.awt.geom.GeneralPath;

public class Geom002 extends JFrame {
    public Geom002(){super("Desenho de Formas arbitrárias");}

    @Override
    public void paint(Graphics g){
        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Insets insets = getInsets();
        g2.translate(insets.left, insets.top);

        /***
        GeneralPath gp = new GeneralPath();
        gp.moveTo(23,33);
        gp.lineTo(20,40);

        gp.quadTo(20,220,100,180);
        gp.curveTo(220,80,260,20,330,180);
        gp.closePath();**/

        int x2Points[] = {0, 100, 0, 100};
        int y2Points[] = {0, 50, 50, 0};

        GeneralPath gp = new GeneralPath(GeneralPath.WIND_EVEN_ODD, x2Points.length);
        gp.moveTo(x2Points[1],y2Points[1]);

        for (int i = 1; i < x2Points.length ; i++) {
            gp.lineTo(x2Points[i],y2Points[i]);
        }
        gp.closePath();
        g2.draw(gp);
    }

    static void main() {
        Geom002 app = new Geom002();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        app.setVisible(true);
        app.setSize(400,300);
    }
}
