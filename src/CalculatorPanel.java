import java.awt.*;
import java.awt.event.*;

public class CalculatorPanel extends Panel {
    Label display;
    CalculatorEngine engine;

    public CalculatorPanel(Frame f) {
        setLayout(null);
        setBounds(0, 0, 360, 500);

        display = new Label();
        display.setBackground(Color.LIGHT_GRAY);
        display.setBounds(50, 50, 260, 60);
        add(display);

        engine = new CalculatorEngine(display);

        String[][] layout = {
                {"CE", "back", "%", "/"},
                {"7", "8", "9", "*"},
                {"4", "5", "6", "-"},
                {"1", "2", "3", "+"},
                {"+/-", "0", ".", "="}
        };

        int startY = 130;
        for (int r = 0; r < layout.length; r++) {
            int startX = 50;
            for (int c = 0; c < layout[r].length; c++) {
                Button b = new Button(layout[r][c]);
                b.setBounds(startX, startY, 50, 50);
                b.addActionListener(engine);
                add(b);
                startX += 70;
            }
            startY += 70;
        }
    }
}
