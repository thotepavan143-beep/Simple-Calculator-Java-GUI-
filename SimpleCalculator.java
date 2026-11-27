
import javax.swing.*;
import java.awt.*;

public class SimpleCalculator extends JFrame {

    private JTextField display;
    private JLabel equationDisplay;

    private double firstNumber = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    public SimpleCalculator() {

        setTitle("Pavan Thote(IT2329)");
        setSize(350, 470);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Display Panel
        JPanel displayPanel = new JPanel(new GridLayout(2, 1));
        displayPanel.setBackground(Color.WHITE);
        displayPanel.setBorder(
            BorderFactory.createEmptyBorder(10, 12, 10, 12)
        );

        equationDisplay = new JLabel(" ");
        equationDisplay.setFont(
            new Font("Arial", Font.PLAIN, 16)
        );
        equationDisplay.setHorizontalAlignment(JLabel.RIGHT);
        equationDisplay.setForeground(Color.GRAY);

        display = new JTextField("0");
        display.setFont(
            new Font("Arial", Font.BOLD, 30)
        );
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(Color.WHITE);
        display.setBorder(
            BorderFactory.createEmptyBorder(5, 0, 5, 0)
        );

        displayPanel.add(equationDisplay);
        displayPanel.add(display);

        add(displayPanel, BorderLayout.NORTH);

        // Button Panel
        JPanel panel = new JPanel(new GridLayout(5, 4, 8, 8));
        panel.setBorder(
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
        );
        panel.setBackground(new Color(235, 235, 235));

        String[] keys = {
            "Clr", "del", "%", "/",
            "7", "8", "9", "*",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "P/N", "0", ".", "="
        };

        for (String key : keys) {

            JButton button = new JButton(key);
            button.setFont(
                new Font("Arial", Font.BOLD, 18)
            );
            button.setFocusPainted(false);
            button.setBorderPainted(false);

            if ("/*-+".contains(key) && key.length() == 1) {
                button.setBackground(new Color(255, 190, 90));

            } else if (key.equals("Clr") || key.equals("del")) {
                button.setBackground(new Color(210, 210, 210));

            } else if (key.equals("=")) {
                button.setBackground(new Color(70, 140, 220));
                button.setForeground(Color.WHITE);

            } else {
                button.setBackground(Color.WHITE);
            }

            button.addActionListener(e -> handleInput(key));
            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);
    }

    // Handle Button Clicks
    private void handleInput(String key) {

        if (key.matches("[0-9]")) {
            enterDigit(key);

        } else if (key.equals(".")) {
            enterDecimal();

        } else if (key.equals("Clr")) {
            clear();

        } else if (key.equals("del")) {
            backspace();

        } else if (key.equals("P/N")) {
            toggleSign();

        } else if (key.equals("%")) {
            percentage();

        } else if (key.equals("=")) {
            calculate();

        } else {
            setOperator(key);
        }
    }

    // Enter Digits
    private void enterDigit(String digit) {

        if (startNewNumber || display.getText().equals("0")) {
            display.setText(digit);
            startNewNumber = false;

        } else {
            display.setText(display.getText() + digit);
        }
    }

    // Enter Decimal
    private void enterDecimal() {

        if (startNewNumber) {
            display.setText("0.");
            startNewNumber = false;

        } else if (!display.getText().contains(".")) {
            display.setText(display.getText() + ".");
        }
    }

    // Set Operator
    private void setOperator(String newOperator) {

        try {
            if (!operator.isEmpty() && !startNewNumber) {
                calculate();
            }

            firstNumber = Double.parseDouble(display.getText());
            operator = newOperator;
            startNewNumber = true;

            equationDisplay.setText(
                formatResult(firstNumber) + " " + operator
            );

        } catch (NumberFormatException ex) {
            showError();
        }
    }

    // Calculate Result
    private void calculate() {

        if (operator.isEmpty()) {
            return;
        }

        try {
            double secondNumber =
                Double.parseDouble(display.getText());

            double result;

            String first = formatResult(firstNumber);
            String second = formatResult(secondNumber);

            switch (operator) {

                case "+":
                    result = firstNumber + secondNumber;
                    break;

                case "-":
                    result = firstNumber - secondNumber;
                    break;

                case "*":
                    result = firstNumber * secondNumber;
                    break;

                case "/":
                    if (secondNumber == 0) {
                        equationDisplay.setText(
                            first + " / " + second + " ="
                        );
                        display.setText("Cannot divide by zero");
                        operator = "";
                        startNewNumber = true;
                        return;
                    }

                    result = firstNumber / secondNumber;
                    break;

                default:
                    return;
            }

            equationDisplay.setText(
                first + " " + operator + " " + second + " ="
            );

            display.setText(formatResult(result));

            firstNumber = result;
            operator = "";
            startNewNumber = true;

        } catch (NumberFormatException ex) {
            showError();
        }
    }

    // Percentage
    private void percentage() {

        try {
            double value =
                Double.parseDouble(display.getText());

            display.setText(formatResult(value / 100));
            startNewNumber = true;

        } catch (NumberFormatException ex) {
            showError();
        }
    }

    // Positive / Negative Toggle
    private void toggleSign() {

        try {
            double value =
                Double.parseDouble(display.getText());

            display.setText(formatResult(-value));

        } catch (NumberFormatException ex) {
            showError();
        }
    }

    // Delete Last Digit
    private void backspace() {

        if (startNewNumber) {
            return;
        }

        String value = display.getText();

        if (value.length() <= 1 ||
            (value.length() == 2 && value.startsWith("-"))) {

            display.setText("0");
            startNewNumber = true;

        } else {
            display.setText(
                value.substring(0, value.length() - 1)
            );
        }
    }

    // Clear Calculator
    private void clear() {

        display.setText("0");
        equationDisplay.setText(" ");

        firstNumber = 0;
        operator = "";
        startNewNumber = true;
    }

    // Format Result
    private String formatResult(double value) {

        if (Double.isNaN(value) || Double.isInfinite(value)) {
            return "Error";
        }

        if (value == Math.floor(value) &&
            Math.abs(value) < 1e15) {

            return String.format("%.0f", value);
        }

        return String.valueOf(value);
    }

    // Error Handling
    private void showError() {

        display.setText("Error");
        equationDisplay.setText(" ");

        operator = "";
        startNewNumber = true;
    }

    // Main Method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            SimpleCalculator calculator =
                new SimpleCalculator();

            calculator.setVisible(true);
        });
    }
}
