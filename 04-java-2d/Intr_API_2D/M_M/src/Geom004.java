import javax.swing.*;
import java.awt.*;
import java.awt.font.TextAttribute;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.Map;

public class Geom004 extends JFrame{
    public Geom004(){super("Trabalhando com APIS de Texto!");}

    @Override
    public void paint(Graphics g){
        Graphics2D g2 = (Graphics2D) g;

        Map<TextAttribute, Object> map = new Hashtable<>();
        map.put(TextAttribute.KERNING, TextAttribute.KERNING_ON);

        Font font = new Font("Dialog",Font.PLAIN,12);
        font = font.deriveFont(map);
        g2.setFont(font);
    }

    static void main() {
        Geom004 app = new Geom004();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        app.setVisible(true);
        app.setSize(400,350);
    }
}
