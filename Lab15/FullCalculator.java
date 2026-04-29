package Lab15;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class FullCalculator extends JFrame{
    JTextArea display;
    JPanel panel;
    String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+"
    };
    JButton[] btn = new JButton[buttons.length];
    double num1 = 0;
    double num2 = 0;
    double result = 0;
    char operator;

    public FullCalculator() {
        super("Калькулятор");
        setSize(300, 400);
        setLayout(new BorderLayout());

        display = new JTextArea(2, 20);
        display.setFont(new Font("Arial", Font.PLAIN, 24));
        display.setEditable(false);
        add(display, BorderLayout.NORTH);

        panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4, 5, 5));

        for (int i = 0; i < buttons.length; i++) {
            btn[i] = new JButton(buttons[i]);
            btn[i].setFont(new Font("Arial", Font.BOLD, 20));

            btn[i].addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String act = e.getActionCommand();

                    if ((act.charAt(0) >= '0' && act.charAt(0) <= '9') || act.equals(".")) {
                        display.append(act);
                    }

                    else if (act.charAt(0) == '+' || act.charAt(0) == '-' ||
                            act.charAt(0) == '*' || act.charAt(0) == '/') {
                        num1 = Double.parseDouble(display.getText());
                        operator = act.charAt(0);
                        display.setText(String.valueOf(operator));
                    }

                    else if (act.equals("=")) {
                        String text = display.getText();

                        if (!Character.isDigit(text.charAt(0))) {
                            text = text.substring(1);
                        }

                        num2 = Double.parseDouble(text);

                        switch (operator) {
                            case '+': result = num1 + num2; break;
                            case '-': result = num1 - num2; break;
                            case '*': result = num1 * num2; break;
                            case '/': result = num2 != 0 ? num1 / num2 : 1000000000; break;
                        }

                        display.setText(String.valueOf(result));
                    }
                }
            });
            panel.add(btn[i]);
        }
        add(panel, BorderLayout.CENTER);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
