package block5.prac22.task2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Практическая работа № 22. Задание 2.
 * Представление (View) в паттерне MVC.
 *
 * ДЛЯ ЗАЩИТЫ:
 * Представление отвечает за отображение графических компонентов пользователю.
 * Вся обработка нажатий делегируется контроллеру через регистрацию слушателей.
 */
public class CalculatorView extends JFrame {

    private final JTextField display = new JTextField();
    private final JPanel buttonPanel = new JPanel();

    // Кнопки калькулятора
    private final String[] buttonLabels = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "sp", "+",
            "C", "="
    };

    private final JButton[] buttons = new JButton[buttonLabels.length];

    public CalculatorView() {
        super("калькулятор");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(320, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        display.setFont(new Font("Monospaced", Font.PLAIN, 20));
        display.setHorizontalAlignment(JTextField.RIGHT);
        add(display, BorderLayout.NORTH);

        buttonPanel.setLayout(new GridLayout(5, 4, 4, 4));
        for (int i = 0; i < buttonLabels.length; i++) {
            buttons[i] = new JButton(buttonLabels[i]);
            buttons[i].setFont(new Font("SansSerif", Font.BOLD, 16));
            buttonPanel.add(buttons[i]);
        }
        add(buttonPanel, BorderLayout.CENTER);
    }

    public String getDisplayText() {
        return display.getText();
    }

    public void setDisplayText(String text) {
        display.setText(text);
    }

    public void appendText(String text) {
        display.setText(display.getText() + text);
    }

    public void addButtonListener(ActionListener listener) {
        for (JButton b : buttons) {
            b.addActionListener(listener);
        }
    }
}
