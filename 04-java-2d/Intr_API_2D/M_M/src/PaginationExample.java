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

public class PaginationExample implements Printable, ActionListener {

    int[] pageBreaks;

    String[] textLines;
    private void initTextLines(){
        if (textLines == null){
            int numLines = 200;
            textLines = new String[numLines];
            for (int i = 0; i < numLines; i++) {
                textLines[i] = "This is Line number" + i;
            }
        }
    }

    @Override
    public int print(Graphics g, PageFormat pf, int pageIndex) throws PrinterException {
       Font font = new Font("Serif", Font.PLAIN,10);
       FontMetrics metrics = g.getFontMetrics(font);
       int lineHeight = metrics.getHeight();

       if (pageBreaks == null){
           initTextLines();
           int linesPage = (int)(pf.getImageableHeight()/lineHeight);
           int numBreaks = (textLines.length-1)/linesPage;
           pageBreaks = new int[numBreaks];
           for (int i = 0; i < numBreaks; i++) {
               pageBreaks[i] = (i+1)*linesPage;
           }
       }

       if (pageIndex > pageBreaks.length){
           return NO_SUCH_PAGE;
       }

       Graphics2D g2d = (Graphics2D) g;
       g2d.translate(pf.getImageableX(), pf.getImageableY());

       int y = 0;
       int start = (pageIndex == 0) ? 0 : pageBreaks[pageIndex-1];
       int end = (pageIndex == pageBreaks.length) ? textLines.length :pageBreaks[pageIndex];
        for (int i = start; i <end ; i++) {
            y += lineHeight;
            g.drawString(textLines[i],0, y );
        }
        return PAGE_EXISTS;
    }



    static void main(String[] args) {
        try {
            String cn = UIManager.getSystemLookAndFeelClassName();
            UIManager.setLookAndFeel(cn);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        JFrame frame = new JFrame("Printing Pagination Example");
        frame.addWindowFocusListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                super.windowClosing(e);
                System.exit(0);
            }
        });
        JButton button = new JButton("Print Pages");
        button.addActionListener(new PaginationExample());
        frame.add("Center", button);
        frame.pack();
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        PrinterJob  job = PrinterJob.getPrinterJob();
        boolean ok = job.printDialog();
        if (ok){
            try {
                job.print();
            } catch (PrinterException ex) {
                throw new RuntimeException(ex);
            }
        }
    }
}
