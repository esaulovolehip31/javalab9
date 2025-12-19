package task2;

public class ProducerConsumerTask {
    public static void main(String[] args) {
        // Створюємо два буфери ємністю 10
        RingBuffer buffer1 = new RingBuffer(10);
        RingBuffer buffer2 = new RingBuffer(10);

        // 1) П'ять потоків генерують рядки в перший буфер
        for (int i = 1; i <= 5; i++) {
            final int threadNum = i;
            Thread producer = new Thread(() -> {
                int msgCount = 1;
                while (true) {
                    try {
                        String msg = "Потік №" + threadNum + " згенерував повідомлення " + msgCount++;
                        buffer1.put(msg);
                        Thread.sleep(10); // Невелика пауза
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            });
            producer.setDaemon(true); // Встановлюємо як демона
            producer.start();
        }

        // 2) Два потоки перекладають з буфера 1 в буфер 2
        for (int i = 1; i <= 2; i++) {
            final int threadNum = i;
            Thread mediator = new Thread(() -> {
                while (true) {
                    try {
                        String received = buffer1.take();
                        // Формуємо нове повідомлення для другого буфера
                        String newMsg = "Потік №" + threadNum + " переклав повідомлення: [" + received + "]";
                        buffer2.put(newMsg);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            });
            mediator.setDaemon(true); // Встановлюємо як демона
            mediator.start();
        }

        // 3) Основний потік вичитує 100 повідомлень з другого буфера
        System.out.println("Main thread started reading...");
        for (int i = 0; i < 100; i++) {
            try {
                String finalMsg = buffer2.take();
                System.out.println("MAIN отримав: " + finalMsg);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Main thread finished reading 100 messages.");
        // Програма завершиться тут, оскільки всі інші потоки - демони.
    }
}
