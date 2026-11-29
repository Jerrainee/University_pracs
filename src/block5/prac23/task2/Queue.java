package block5.prac23.task2;

/**
 * Практическая работа № 23. Задание 2.
 * Интерфейс очереди (Queue) с описанием контракта.
 *
 * КОНТРАКТ:
 * Модель: FIFO (First In First Out)
 * Инвариант: размер size >= 0
 */
public interface Queue {

    // Pre: element != null
    // Post: size' = size + 1 && элемент добавлен в конец очереди
    void enqueue(Object element);

    // Pre: size > 0
    // Post: R = первый элемент очереди && состояние не изменилось
    Object element();

    // Pre: size > 0
    // Post: R = первый элемент очереди && size' = size - 1 && элемент удален
    Object dequeue();

    // Post: R = текущее количество элементов
    int size();

    // Post: R = (size == 0)
    boolean isEmpty();

    // Post: size = 0 && все элементы удалены
    void clear();
}
