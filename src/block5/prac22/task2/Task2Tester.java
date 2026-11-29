package block5.prac22.task2;

public class Task2Tester {
    public static void main(String[] args) {
        CalculatorModel model = new CalculatorModel();
        CalculatorView view = new CalculatorView();
        new CalculatorController(model, view);

        view.setDisplayText("3 4 +");
        double res = model.calculate(view.getDisplayText());
        System.out.println("результат: " + res);

        // view.setVisible(true);
        System.out.println("готово");
    }
}
