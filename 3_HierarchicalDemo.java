import java.util.Scanner;

// Parent class
class Account {
    String accountHolder;
    double balance;

    void showBalance() {
        System.out.println(accountHolder + "'s Balance: " + balance);
    }
}

// Child 1 - extends Account
class SavingsAccount extends Account {
    double interestRate;

    void addInterest() {
        balance += balance * interestRate / 100;
    }
}

// Child 2 - also extends Account (sibling of SavingsAccount)
class CurrentAccount extends Account {
    double overdraftLimit;

    void withdraw(double amount) {
        if (amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Overdraft limit exceeded!");
        }
    }
}

public class HierarchicalDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SavingsAccount sa = new SavingsAccount();
        System.out.print("Enter Savings Holder Name: ");
        sa.accountHolder = sc.nextLine();
        System.out.print("Enter Balance: ");
        sa.balance = sc.nextDouble();
        System.out.print("Enter Interest Rate: ");
        sa.interestRate = sc.nextDouble();
        sa.addInterest();
        sa.showBalance();

        sc.nextLine(); // consume leftover newline before next nextLine()

        CurrentAccount ca = new CurrentAccount();
        System.out.print("Enter Current Account Holder Name: ");
        ca.accountHolder = sc.nextLine();
        System.out.print("Enter Balance: ");
        ca.balance = sc.nextDouble();
        System.out.print("Enter Overdraft Limit: ");
        ca.overdraftLimit = sc.nextDouble();
        System.out.print("Enter Withdrawal Amount: ");
        double amt = sc.nextDouble();
        ca.withdraw(amt);
        ca.showBalance();

        sc.close();
    }
}
