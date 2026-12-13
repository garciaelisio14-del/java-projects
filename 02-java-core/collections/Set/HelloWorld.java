import java.awt.Graphics;
import javax.swing.JPanel;
import javax.swing.JFrame;

public class HelloWorld extends JPanel {
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawString("Hello, world!", 10, 10);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Hello World");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new HelloWorld());
        frame.setSize(200, 100);
        frame.setVisible(true);
    }
}
