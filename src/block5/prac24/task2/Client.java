package block5.prac24.task2;

/**
 * Клиент, использующий стул.
 */
public class Client {
    private Chair chair;

    public void setChair(Chair chair) {
        this.chair = chair;
    }

    public void sit() {
        if (chair == null) {
            System.out.println("нет стула");
        } else {
            System.out.println("сел");
        }
    }
}
