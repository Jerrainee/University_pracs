package block5.prac24.task1;

/**
 * Тестирование фабрики комплексных чисел.
 */
public class Task1Tester {
    public static void main(String[] args) {
        ComplexAbstractFactory factory = new ConcreteFactory();
        Complex c1 = factory.createComplex();
        Complex c2 = factory.createComplex(3, 4);
        Complex c3 = factory.createComplex(5, -2);

        System.out.println("число 1: " + c1);
        System.out.println("число 2: " + c2);
        System.out.println("число 3: " + c3);
    }
}
