package block5.prac22.task2;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Практическая работа № 22. Задание 2.
 * Контроллер (Controller) в паттерне MVC.
 *
 * ДЛЯ ЗАЩИТЫ:
 * Контроллер связывает модель и представление.
 * Он перехватывает действия пользователя из View, передает данные в Model,
 * а результат передает обратно во View для отрисовки.
 */
public class CalculatorController implements ActionListener {

    private final CalculatorModel model;
    private final CalculatorView view;

    public CalculatorController(CalculatorModel model, CalculatorView view) {
        this.model = model;
        this.view = view;
        this.view.addButtonListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if (cmd.equals("C")) {
            view.setDisplayText("");
        } else if (cmd.equals("sp")) {
            // пробел для разделения операндов RPN
            view.appendText(" ");
        } else if (cmd.equals("=")) {
            try {
                double result = model.calculate(view.getDisplayText());
                view.setDisplayText(String.valueOf(result));
            } catch (Exception ex) {
                view.setDisplayText("ошибка: " + ex.getMessage());
            }
        } else if (cmd.equals("+") || cmd.equals("-") || cmd.equals("*") || cmd.equals("/")) {
            // операцию обрамляем пробелами для RPN
            view.appendText(" " + cmd + " ");
        } else {
            view.appendText(cmd);
        }
    }
}
