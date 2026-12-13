import javax.swing.*;
import java.awt.geom.*;
import java.awt.*;

public class DemoEstrelaRotativa extends JFrame {
    public DemoEstrelaRotativa(){
        super("Estrelas em rotação - GeneralPath");
    }

    @Override
    public void paint(Graphics g){
        super.paint(g);
        Graphics2D g2d = (Graphics2D) g;

        int[] xPontos = {55,67,109,73,83,55,27,37,1,43};
        int[] yPontos = {0,36,36,54,96,72,96,54,36,36};

        GeneralPath estrela = new GeneralPath();
        estrela.moveTo(xPontos[0],yPontos[0]);

        for (int x = 1; x < xPontos.length; x++) {
            estrela.lineTo(xPontos[x],yPontos[x]);
        }
        estrela.closePath();

        g2d.translate(200,200);
        for (int i = 1; i <= 20; i++) {
            g2d.rotate(Math.PI / 10.0);

            g2d.setColor(new Color(
                    (int) (Math.random() * 256),
                    (int) (Math.random() * 256),
                    (int) (Math.random() * 256)
            ));
            g2d.fill(estrela);
        }
    }

    static void main(String[] args) {
        DemoEstrelaRotativa dm = new DemoEstrelaRotativa();
        dm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        dm.setSize(400,400);
        dm.setVisible(true);
    }
}
