package block5.prac22.task2;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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
            // разделитель операндов
            view.appendText(" ");
        } else if (cmd.equals("=")) {
            try {
                double result = model.calculate(view.getDisplayText());
                view.setDisplayText(String.valueOf(result));
            } catch (Exception ex) {
                view.setDisplayText("ошибка: " + ex.getMessage());
            }
        } else if (cmd.equals("+") || cmd.equals("-") || cmd.equals("*") || cmd.equals("/")) {
            // пробелы вокруг операции
            view.appendText(" " + cmd + " ");
        } else {
            view.appendText(cmd);
        }
    }
}
