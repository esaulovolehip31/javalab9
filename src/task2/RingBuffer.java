package task2;

public class RingBuffer {
    private final String[] buffer;
    private int head = 0; // Індекс для читання (головний)
    private int tail = 0; // Індекс для запису (кінцевий)
    private int count = 0; // Поточна кількість елементів
    private final int capacity;

    public RingBuffer(int capacity) {
        this.capacity = capacity;
        this.buffer = new String[capacity];
    }

    // Метод додавання даних
    public synchronized void put(String message) throws InterruptedException {
        // Якщо буфер повний, чекаємо
        while (count == capacity) {
            wait();
        }

        buffer[tail] = message;
        // Корекція індексу (замикання в кільце)
        tail = (tail + 1) % capacity;
        count++;

        // Повідомляємо потоки, що чекають на читання
        notifyAll();
    }

    // Метод видобування даних
    public synchronized String take() throws InterruptedException {
        // Якщо буфер порожній, чекаємо
        while (count == 0) {
            wait();
        }

        String message = buffer[head];
        // Корекція індексу (замикання в кільце)
        head = (head + 1) % capacity;
        count--;

        // Повідомляємо потоки, що чекають на запис (звільнилося місце)
        notifyAll();
        return message;
    }
}
