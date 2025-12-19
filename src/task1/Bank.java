package task1;

import java.util.List;

public class Bank {

    // Реалізація методу transfer з захистом від Deadlock
    public void transfer(Account from, Account to, int amount) {
        if (from.getId() == to.getId()) return; // Не можна переказати самому собі

        // Визначаємо порядок блокування за ID, щоб уникнути Deadlock
        Account firstLock = from.getId() < to.getId() ? from : to;
        Account secondLock = from.getId() < to.getId() ? to : from;

        synchronized (firstLock) {
            synchronized (secondLock) {
                // Перевірка: чи достатньо коштів
                if (from.getBalance() >= amount) {
                    from.withdraw(amount);
                    to.deposit(amount);
                }
            }
        }
    }

    // Метод для підрахунку загальної суми грошей в банку
    public long getTotalBalance(List<Account> accounts) {
        long total = 0;
        // Блокуємо всі акаунти, щоб отримати точний знімок стану
        for (Account acc : accounts) {
            synchronized (acc) {
                total += acc.getBalance();
            }
        }
        return total;
    }
}
