package block5.prac24.task2;

public interface AbstractChairFactory {
    VictorianChair createVictorianChair(int age);
    VictorianChair createVictorianChair();
    MagicChair createMagicChair();
    FunctionalChair createFunctionalChair();
}
