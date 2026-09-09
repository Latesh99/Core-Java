import java.util.Scanner;

// Parent class
class Account {
    String accountHolder;
    double balance;

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + " | New Balance: " + balance);
    }

    void showDetails() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

// Child class - inherits from Account (SINGLE INHERITANCE)
class SavingsAccount extends Account {
    double interestRate;

    void addInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        System.out.println("Interest Added: " + interest + " | New Balance: " + balance);
    }
}

public class SingleInheritanceDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SavingsAccount acc = new SavingsAccount();

        System.out.print("Enter Account Holder Name: ");
        acc.accountHolder = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        acc.balance = sc.nextDouble();

        System.out.print("Enter Interest Rate (%): ");
        acc.interestRate = sc.nextDouble();

        System.out.print("Enter Deposit Amount: ");
        double dep = sc.nextDouble();
        acc.deposit(dep);

        acc.addInterest();
        acc.showDetails();

        sc.close();
    }
}
