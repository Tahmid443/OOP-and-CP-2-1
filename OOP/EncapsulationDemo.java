// File: EncapsulationDemo.java
class BankAccount {
    private double balance;                    // hidden data

    public void deposit(double amt) {          // controlled access
        if (amt > 0) balance += amt;
    }
    public void withdraw(double amt) {
        if (amt > 0 && amt <= balance) balance -= amt;
        else System.out.println("Insufficient funds");
    }
    public double getBalance() { return balance; }   // getter
}

public class EncapsulationDemo {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        acc.deposit(1000);
        acc.withdraw(300);
        // acc.balance = 99999;   // ERROR: private — protected by encapsulation
        System.out.println("Balance: " + acc.getBalance());
    }
}