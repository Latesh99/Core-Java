import java.util.Scanner;

// Base class
class Account {
    String accountHolder;
    double balance;

    void showBalance() {
        System.out.println(accountHolder + "'s Balance: " + balance);
    }
}

interface InterestBearing {
    void addInterest();
}

interface LoanEligible {
    void checkLoanEligibility();
}

// Hierarchical: SavingsAccount and CurrentAccount both extend Account
// Multiple: SavingsAccount also implements two interfaces
class SavingsAccount extends Account implements InterestBearing, LoanEligible {
    double interestRate;

    public void addInterest() {
        balance += balance * interestRate / 100;
        System.out.println("Interest Added. Balance: " + balance);
    }

    public void checkLoanEligibility() {
        System.out.println(balance > 50000 ? "Loan Approved" : "Loan Denied");
    }
}

class CurrentAccount extends Account implements LoanEligible {
    double overdraftLimit;

    public void checkLoanEligibility() {
        System.out.println(overdraftLimit > 10000 ? "Loan Approved" : "Loan Denied");
    }
}

public class HybridInheritanceDemo {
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
        sa.checkLoanEligibility();
        sa.showBalance();

        sc.close();
    }
}
