package lld.oop;

// Encapsulation: data ko private rakhte hain taaki bahar se koi invalid state set na kar sake.
// LLD me har entity apna state khud protect karti hai.
class BankAccount {
    private String owner;
    private double balance;

    public BankAccount(String owner, double initialBalance) {
        this.owner = owner;
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        }
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount");
            return;
        }
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            System.out.println("Insufficient balance or invalid amount");
            return false;
        }
        balance -= amount;
        return true;
    }

    public double getBalance() {
        return balance;
    }

    public String getOwner() {
        return owner;
    }
}

public class EncapsulationDemo {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("Aditya", 1000);
        acc.deposit(500);
        acc.withdraw(200);
        // acc.balance = -500; // compile error: direct access blocked
        System.out.println(acc.getOwner() + " balance: " + acc.getBalance());
    }
}
