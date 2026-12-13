import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main(String[] args) {

        List<MyShape> formas = new ArrayList<>();

        MyLine linha = new MyLine();
        linha.setPoint1(20,20);
        linha.setPoint2(150, 120);
        formas.add(linha);

        MyRectangle rect1 = new MyRectangle();
        rect1.setPoint1(180, 20);
        rect1.setPoint2(300, 100);
        rect1.setCor(Color.blue);
        rect1.setPreenchido(false);
        formas.add(rect1);

        MyRectangle rect2 = new MyRectangle();
        rect2.setPoint1(320, 20);
        rect2.setPoint2(420, 100);
        rect2.setCor(Color.green);
        rect2.setPreenchido(true);
        formas.add(rect2);

        MyOval oval = new MyOval();
        oval.setPoint1(420, 20);
        oval.setPoint2(200, 100);
        oval.setCor(Color.CYAN);
        oval.setPreenchido(true);
        formas.add(oval);

        PainelDesenho painel = new PainelDesenho(formas);

        JFrame frame = new JFrame("Versao Simplificada");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(painel);
        frame.setSize(500, 250);
        frame.setVisible(true);
    }
}
