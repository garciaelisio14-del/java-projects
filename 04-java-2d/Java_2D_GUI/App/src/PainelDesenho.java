import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PainelDesenho extends JPanel {
    private List<MyShape> formas;

    public PainelDesenho(List<MyShape> formas){
        this.formas = formas;
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2D = (Graphics2D) g;

        for (MyShape forma : formas){
            forma.draw(g2D);
        }
    }
}
