import java.awt.*;
import java.awt.event.*;

public class CalculatorFrame extends Frame {
    public CalculatorFrame(String title) {
        super(title);
        setSize(360, 500);
        setLayout(null);
        setVisible(true);

        CalculatorPanel panel = new CalculatorPanel(this);
        add(panel);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
                System.exit(0);
            }
        });
    }
}