class BankAccount {

    private int balance = 1000;

    // Deposit money
    synchronized void deposit(int amount) {

        balance += amount;

        System.out.println(
            Thread.currentThread().getName() +
            " deposited " + amount +
            " | Balance = " + balance
        );

        // Notify waiting withdrawal threads
        notifyAll();
    }

    // Withdraw money
    synchronized void withdraw(int amount) {

        try {

            // Wait until sufficient balance is available
            while (balance < amount) {

                System.out.println(
                    Thread.currentThread().getName() +
                    " waiting to withdraw " + amount
                );

                wait();
            }

            balance -= amount;

            System.out.println(
                Thread.currentThread().getName() +
                " withdrew " + amount +
                " | Balance = " + balance
            );

        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    synchronized int getBalance() {
        return balance;
    }
}


class DepositThread extends Thread {

    BankAccount account;

    DepositThread(BankAccount account, String name) {
        super(name);
        this.account = account;
    }

    public void run() {

        for (int i = 1; i <= 3; i++) {

            account.deposit(500);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}


class WithdrawThread extends Thread {

    BankAccount account;

    WithdrawThread(BankAccount account, String name) {
        super(name);
        this.account = account;
    }

    public void run() {

        for (int i = 1; i <= 3; i++) {

            account.withdraw(700);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}


public class Prog5 {

    public static void main(String[] args) throws InterruptedException {

        // Shared resource
        BankAccount account = new BankAccount();

        // Multiple threads accessing same account
        DepositThread d1 =
            new DepositThread(account, "Depositor-1");

        DepositThread d2 =
            new DepositThread(account, "Depositor-2");

        WithdrawThread w1 =
            new WithdrawThread(account, "Withdrawer-1");

        WithdrawThread w2 =
            new WithdrawThread(account, "Withdrawer-2");

        // Start threads
        d1.start();
        d2.start();
        w1.start();
        w2.start();

        // Wait for all threads
        d1.join();
        d2.join();
        w1.join();
        w2.join();

        System.out.println(
            "\nFinal Balance = " + account.getBalance()
        );
    }
}