package block5.prac24.task2;

/**
 * Практическая работа № 24. Задание 2.
 * Абстрактная фабрика стульев.
 */
public interface AbstractChairFactory {
    VictorianChair createVictorianChair(int age);
    VictorianChair createVictorianChair();
    MagicChair createMagicChair();
    FunctionalChair createFunctionalChair();
}
