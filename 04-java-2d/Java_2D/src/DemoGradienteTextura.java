import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;

public class DemoGradienteTextura extends JFrame {
    public DemoGradienteTextura(){
        super("Gradiente e Textura");
    }

    @Override
    public void paint(Graphics g){
        super.paint(g);
        Graphics2D g2d = (Graphics2D) g;

        g2d.setPaint(new GradientPaint(20,30,Color.green,100,100,Color.white,true));
        g2d.fill(new Ellipse2D.Double(20,30,100,100));

        BufferedImage img = new BufferedImage(10,10, BufferedImage.TYPE_INT_RGB);
        Graphics2D gImg = img.createGraphics();
        gImg.setColor(Color.orange);
        gImg.fillRect(0,0,10,10);
        gImg.setColor(Color.darkGray);
        gImg.fillRect(0,0,5,5);
        gImg.fillRect(5,5,5,5);

        g2d.setPaint(new TexturePaint(img,new Rectangle(10,10)));
        g2d.fill(new RoundRectangle2D.Double(150,30,100,100,30,30));
    }

    static void main(String[] args) {
        DemoGradienteTextura dgt = new DemoGradienteTextura();
        dgt.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        dgt.setSize(300, 200);
        dgt.setVisible(true);
    }
}
