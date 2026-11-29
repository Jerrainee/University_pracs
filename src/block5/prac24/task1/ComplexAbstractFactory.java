package block5.prac24.task1;

/**
 * Практическая работа № 24. Задание 1.
 * Интерфейс фабрики комплексных чисел по UML.
 */
public interface ComplexAbstractFactory {
    Complex createComplex();
    Complex createComplex(int real, int image);
}
