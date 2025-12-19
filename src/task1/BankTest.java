package task1;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class BankTest {
    public static void main(String[] args) throws InterruptedException {
        Bank bank = new Bank();
        List<Account> accounts = new ArrayList<>();
        int numberOfAccounts = 100; // Кількість рахунків

        // Створення рахунків з випадковою кількістю грошей
        Random random = new Random();
        for (int i = 0; i < numberOfAccounts; i++) {
            accounts.add(new Account(1000 + random.nextInt(5000)));
        }

        // Підрахунок початкової суми
        long initialSum = bank.getTotalBalance(accounts);
        System.out.println("Початкова сума грошей в банку: " + initialSum);

        // Запуск тисяч потоків для переказів
        int numberOfThreads = 2000;
        ExecutorService service = Executors.newFixedThreadPool(100);

        for (int i = 0; i < numberOfThreads; i++) {
            service.submit(() -> {
                Account from = accounts.get(random.nextInt(numberOfAccounts));
                Account to = accounts.get(random.nextInt(numberOfAccounts));
                int amount = random.nextInt(500); // Випадкова сума переказу
                bank.transfer(from, to, amount);
            });
        }

        service.shutdown();
        // Чекаємо завершення всіх потоків (таймаут 1 хвилина)
        if (!service.awaitTermination(1, TimeUnit.MINUTES)) {
            System.err.println("Не всі транзакції встигли виконатися!");
        }

        // 4. Підрахунок фінальної суми
        long finalSum = bank.getTotalBalance(accounts);
        System.out.println("Фінальна сума грошей в банку:  " + finalSum);

        // Перевірка цілісності даних
        if (initialSum == finalSum) {
            System.out.println("SUCCESS: Сума грошей не змінилася.");
        } else {
            System.err.println("FAILURE: Сума грошей змінилася!");
        }
    }
}
