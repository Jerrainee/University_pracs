package block5.prac24.task2;

public class Task2Tester {
    public static void main(String[] args) {
        AbstractChairFactory factory = new ChairFactory();
        Client client = new Client();

        VictorianChair vChair = factory.createVictorianChair(150);
        System.out.println("возраст: " + vChair.getAge());
        client.setChair(vChair);
        client.sit();

        MagicChair mChair = factory.createMagicChair();
        mChair.doMagic();
        client.setChair(mChair);
        client.sit();

        FunctionalChair fChair = factory.createFunctionalChair();
        System.out.println("сумма: " + fChair.sum(5, 7));
        client.setChair(fChair);
        client.sit();
    }
}
