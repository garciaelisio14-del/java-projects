import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;

public class PrintUIWindow implements Printable, ActionListener
{
    JFrame frame;
    public int print(Graphics g, PageFormat pf, int page)throws PrinterException{
        if (page > 0){
            return NO_SUCH_PAGE;
        }
        Graphics2D g2d = (Graphics2D) g;
        g2d.translate(pf.getImageableX(), pf.getImageableY());

        frame.printAll(g);
        return PAGE_EXISTS;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        PrinterJob job = PrinterJob.getPrinterJob();
        job.setPrintable(this);
        boolean ok = job.printDialog();
        if (ok){
            try {
                job.print();
            } catch (PrinterException ex) {
                throw new RuntimeException(ex);
            }
        }
    }

    public PrintUIWindow(JFrame f){
        frame = f;
    }

    static void main(String[] args) {
        UIManager.put("swing.boldMetal", Boolean.FALSE);
        JFrame frame1 = new JFrame("Print UI Example");
        frame1.addWindowFocusListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                super.windowClosing(e);
                System.exit(0);
            }
        });
        JTextArea text = new JTextArea(50, 20);
        for (int i = 1; i <= 50 ; i++) {
            text.append("Line " + i + "\n");
        }

        JScrollPane pane = new JScrollPane(text);
        pane.setPreferredSize(new Dimension(250,200));
        frame1.add("Center",pane);
        JButton button = new JButton("Print This Window");
        button.addActionListener(new PrintUIWindow(frame1));
        frame1.add("South",button);
        frame1.pack();
        frame1.setVisible(true);
    }
}
