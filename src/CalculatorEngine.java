import java.awt.*;
import java.awt.event.*;

public class CalculatorEngine implements ActionListener {
    private Label display;
    private double num1 = 0, num2 = 0, result = 0;
    private int operation = 0;
    private boolean startNew = false;

    public CalculatorEngine(Label display) {
        this.display = display;
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        String text = display.getText();

        try {
            switch (cmd) {
                case "CE":
                    num1 = num2 = result = 0;
                    operation = 0;
                    display.setText("");
                    break;

                case "back":
                    if (text.length() > 0)
                        display.setText(text.substring(0, text.length() - 1));
                    break;

                case "+/-":
                    if (!text.isEmpty()) {
                        if (text.startsWith("-"))
                            display.setText(text.substring(1));
                        else
                            display.setText("-" + text);
                    }
                    break;

                case "+":
                case "-":
                case "*":
                case "/":
                case "%":
                    num1 = Double.parseDouble(text);
                    operation = getOpCode(cmd);
                    display.setText("");
                    break;

                case "=":
                    num2 = Double.parseDouble(text);
                    result = calculate(num1, num2, operation);
                    display.setText(String.valueOf(result));
                    startNew = true;
                    break;

                default: // numbers and dot
                    if (startNew) {
                        display.setText(cmd);
                        startNew = false;
                    } else {
                        display.setText(text + cmd);
                    }
                    break;
            }
        } catch (Exception ex) {
            display.setText("Error");
        }
    }

    private int getOpCode(String op) {
        switch (op) {
            case "+": return 1;
            case "-": return 2;
            case "*": return 3;
            case "/": return 4;
            case "%": return 5;
        }
        return 0;
    }

    private double calculate(double a, double b, int op) {
        switch (op) {
            case 1: return a + b;
            case 2: return a - b;
            case 3: return a * b;
            case 4: return b != 0 ? a / b : 0;
            case 5: return a % b;
            default: return 0;
        }
    }
}
