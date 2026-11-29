package block5.prac22.task2;

/**
 * Тестирование калькулятора по паттерну MVC.
 */
public class Task2Tester {
    public static void main(String[] args) {
        CalculatorModel model = new CalculatorModel();
        CalculatorView view = new CalculatorView();
        new CalculatorController(model, view);

        // тест логики контроллера и модели
        view.setDisplayText("3 4 +");
        double res = model.calculate(view.getDisplayText());
        System.out.println("результат: " + res);

        // для запуска GUI раскомментировать:
        // view.setVisible(true);
        System.out.println("готово");
    }
}
