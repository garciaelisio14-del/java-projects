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

public class HelloWorldPrinter implements Printable, ActionListener {

    @Override
    public int print(Graphics g, PageFormat pf, int page) throws PrinterException {
        if (page < 0){
            return NO_SUCH_PAGE;
        }
        Graphics2D g2d = (Graphics2D)g;
        g2d.translate(pf.getImageableX(), pf.getImageableY());

        g.drawString("Hello world!", 100,100);

        return PAGE_EXISTS;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        PrinterJob job = PrinterJob.getPrinterJob();
        job.setPrintable(this);
        boolean ok = job.printDialog();
        if (ok){
            try{
                job.print();
            } catch (PrinterException ex) {
                throw new RuntimeException(ex);
            }
        }
    }

    static void main(String[] args) {
        UIManager.put("swing.boldMetal", Boolean.FALSE);
        JFrame frame = new JFrame("Hello World Printer");
        frame.addWindowFocusListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                super.windowClosing(e);
                System.exit(0);
            }
        });
        JButton button = new JButton("Print Hello World");
        button.addActionListener(new HelloWorldPrinter());
        frame.add("Center", button);
        frame.pack();
        frame.setVisible(true);
    }
}
