package task1;

import java.util.concurrent.atomic.AtomicInteger;

public class Account {
    private final int id;
    private int balance;
    // Статичний лічильник для генерації унікальних ID
    private static final AtomicInteger idGenerator = new AtomicInteger(0);

    public Account(int initialBalance) {
        this.id = idGenerator.getAndIncrement();
        this.balance = initialBalance;
    }

    public int getId() {
        return id;
    }

    public int getBalance() {
        return balance;
    }

    public void withdraw(int amount) {
        this.balance -= amount;
    }

    public void deposit(int amount) {
        this.balance += amount;
    }
}