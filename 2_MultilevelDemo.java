import java.util.Scanner;

// Level 1 - Grandparent
class Account {
    String accountHolder;
    double balance;

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }
}

// Level 2 - Parent (inherits from Account)
class SavingsAccount extends Account {
    double interestRate;

    void addInterest() {
        balance += balance * interestRate / 100;
        System.out.println("Interest added. Balance: " + balance);
    }
}

// Level 3 - Child (inherits from SavingsAccount, which inherits from Account)
class FixedDepositAccount extends SavingsAccount {
    int tenureMonths;

    void maturityDetails() {
        System.out.println("FD Matures in " + tenureMonths + " months with balance: " + balance);
    }
}

public class MultilevelDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FixedDepositAccount fd = new FixedDepositAccount();

        System.out.print("Enter Account Holder Name: ");
        fd.accountHolder = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        fd.balance = sc.nextDouble();

        System.out.print("Enter Interest Rate: ");
        fd.interestRate = sc.nextDouble();

        System.out.print("Enter Tenure (months): ");
        fd.tenureMonths = sc.nextInt();

        fd.addInterest();          // from SavingsAccount (Level 2)
        fd.maturityDetails();      // from FixedDepositAccount (Level 3)
        fd.deposit(500);           // from Account (Level 1, the grandparent)

        sc.close();
    }
}
