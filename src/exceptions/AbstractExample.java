package exceptions;

abstract class BankAccount {

    double balance;
    BankAccount(double balance) {
        this.balance = balance;
    }

    // Common method
    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }

    abstract void withdraw(double amount);

    void checkBalance() {
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    void withdraw(double amount) {

        if (balance - amount >= 1000) {
            balance = balance - amount;
            System.out.println("Savings withdrawal successful");
        } else {
            System.out.println("Minimum balance of 1000 required");
        }
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(double balance) {
        super(balance);
    }

    @Override
    void withdraw(double amount) {

        if (balance >= amount) {
            balance = balance - amount;
            System.out.println("Current account withdrawal successful");
        } else {
            System.out.println("Insufficient balance");
        }
    }
}
public class AbstractExample {
    static void main(String[] args) {

        BankAccount savings = new SavingsAccount(5000);

        savings.deposit(2000);
        savings.withdraw(3000);
        savings.checkBalance();

        System.out.println("----------------");

        BankAccount current = new CurrentAccount(5000);

        current.withdraw(4500);
        current.checkBalance();
    }
}
