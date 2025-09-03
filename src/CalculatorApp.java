import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorApp extends JFrame {
    private JTextField display;
    private boolean startNewNumber = true;

    public CalculatorApp() {

        setTitle("Calculator");
        setSize(400, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(30, 30, 30));


        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 28));
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setEditable(false);
        display.setBackground(new Color(50, 50, 50));
        display.setForeground(Color.WHITE);
        display.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        add(display, BorderLayout.NORTH);


        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 4, 8, 8));
        buttonPanel.setBackground(new Color(30, 30, 30));
        add(buttonPanel, BorderLayout.CENTER);


        String[] buttons = {
                "C", "←", "/", "*",
                "7", "8", "9", "-",
                "4", "5", "6", "+",
                "1", "2", "3", "=",
                "0", ".", "", ""
        };

        for (String text : buttons) {
            if (text.isEmpty()) {
                buttonPanel.add(new JLabel()); // Empty space
                continue;
            }
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 22));
            btn.setFocusPainted(false);


            if (text.matches("[0-9]") || text.equals(".")) {
                btn.setBackground(new Color(60, 63, 65));
                btn.setForeground(Color.WHITE);
            } else if (text.equals("=")) {
                btn.setBackground(new Color(0, 153, 76));
                btn.setForeground(Color.WHITE);
            } else if (text.equals("C")) {
                btn.setBackground(new Color(204, 0, 0));
                btn.setForeground(Color.WHITE);
            } else {
                btn.setBackground(new Color(0, 102, 204));
                btn.setForeground(Color.WHITE);
            }

            btn.addActionListener(new ButtonClickListener(text));
            buttonPanel.add(btn);
        }
    }

    private class ButtonClickListener implements ActionListener {
        private String value;

        public ButtonClickListener(String value) {
            this.value = value;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            String currentText = display.getText();

            if (value.matches("[0-9]") || value.equals(".")) { // Numbers & dot
                if (startNewNumber) {
                    display.setText(value);
                    startNewNumber = false;
                } else {
                    display.setText(currentText + value);
                }
            }
            else if ("C".equals(value)) { // Clear
                display.setText("");
                startNewNumber = true;
            }
            else if ("←".equals(value)) { // Backspace
                if (!currentText.isEmpty()) {
                    display.setText(currentText.substring(0, currentText.length() - 1));
                }
            }
            else if ("=".equals(value)) { // Equals
                try {
                    double result = evalExpression(currentText);
                    display.setText(currentText + " = " + result);
                    startNewNumber = true;
                } catch (Exception ex) {
                    display.setText("Error");
                    startNewNumber = true;
                }
            }
            else { // Operators
                if (!currentText.isEmpty() && !startNewNumber) {
                    display.setText(currentText + " " + value + " ");
                }
            }
        }
    }


    private double evalExpression(String expr) {
        expr = expr.trim();
        String[] parts = expr.split(" ");
        if (parts.length < 3) return Double.parseDouble(parts[0]);

        double num1 = Double.parseDouble(parts[0]);
        String op = parts[1];
        double num2 = Double.parseDouble(parts[2]);

        return calculate(num1, num2, op);
    }

    // Perform calculation
    private double calculate(double num1, double num2, String op) {
        switch (op) {
            case "+": return num1 + num2;
            case "-": return num1 - num2;
            case "*": return num1 * num2;
            case "/": return (num2 != 0) ? num1 / num2 : 0;
            default: return 0;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CalculatorApp calc = new CalculatorApp();
            calc.setVisible(true);
        });
    }
}
