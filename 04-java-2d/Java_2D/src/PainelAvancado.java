import java.awt.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;
import javax.swing.*;

public class PainelAvancado extends JFrame{
    public PainelAvancado(){
        super("Exercicio - Gradiente & Textura");
    }

    @Override
    public void paint(Graphics g){
        super.paint(g);
        Graphics2D g2d = (Graphics2D) g;

        g2d.setPaint(new GradientPaint(120,30,Color.pink,80,80,Color.magenta,false));
        g2d.fill(new Rectangle2D.Double(120,30,80,80));

        BufferedImage bf = new BufferedImage(8,8,BufferedImage.TYPE_INT_RGB);
        Graphics2D gImg = bf.createGraphics();
        gImg.setColor(Color.orange);
        gImg.fillRect(0,0,4,8);
        gImg.setColor(Color.BLACK);
        gImg.fillRect(4,0,4,8);

        g2d.setPaint(new TexturePaint(bf,new Rectangle(8,8)));
        g2d.fill(new RoundRectangle2D.Double(220,30,80,80,30,30));
    }

    static void main(String[] args) {
        PainelAvancado app = new PainelAvancado();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        app.setSize(500,150);
        app.setVisible(true);
    }
}
