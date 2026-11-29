package block5.prac24.task1;

/**
 * Практическая работа № 24. Задание 1.
 * Конкретная фабрика создания комплексных чисел.
 */
public class ConcreteFactory implements ComplexAbstractFactory {

    @Override
    public Complex createComplex() {
        return new Complex(0, 0);
    }

    @Override
    public Complex createComplex(int real, int image) {
        return new Complex(real, image);
    }
}
