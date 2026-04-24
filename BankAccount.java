package startProject;
public class BankAccount {

    long accountNo;
    String name;
    double balance;

    public BankAccount(long accountNo, String name, double balance) {
        this.accountNo = accountNo;
        this.name = name;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("✔ Deposited: " + amount);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("✔ Withdrawn: " + amount);
        } else {
            System.out.println("❌ Insufficient Balance!");
        }
    }

    void display() {
        System.out.println("\n===== ACCOUNT DETAILS =====");
        System.out.println("Account No : " + accountNo);
        System.out.println("Name       : " + name);
        System.out.println("Balance    : " + balance);
    }
}