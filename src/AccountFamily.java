import java.util.Scanner;

public class AccountFamily {
    static double readAmount(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextDouble()) {
                double v = sc.nextDouble();
                if (v >= 0 && Double.isFinite(v))
                    return v;
            } else {
                sc.next();
            }
            System.out.println("Invalid input. Enter a non-negative number.");
        }
    }

    static void show(Account[] list) {
        System.out.printf("%-7s%-10s%-9s%12s%11s%n",
                "AccNo", "Holder", "Type", "Balance", "Interest");
        for (Account a : list) {
            System.out.printf("%-7d%-10s%-9s%12.2f%11.2f%n",
                    a.accNo, a.holder, a.type(),
                    a.balance, a.interest());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account[] list = {
            new SavingsAccount(101, "Ravi", 10000),
            new CurrentAccount(102, "Anita", 5000),
            new FixedDepositAccount(103, "John", 50000)
        };

        System.out.println("--------------- ACCOUNT DETAILS ---------------");
        show(list);

        for (Account a : list) {
            System.out.println("\n" + a.type() + " account of " + a.holder);
            a.deposit(readAmount(sc, "Deposit amount: "));
            double amt = readAmount(sc, "Withdraw amount: ");
            if (a.withdraw(amt))
                System.out.printf("Withdrawn. New balance: %.2f%n", a.balance);
            else
                System.out.println("Withdrawal not allowed.");
        }

        System.out.println("\n--------------- UPDATED DETAILS ---------------");
        show(list);
        sc.close();
    }
}

class Account {
    protected int accNo;
    protected String holder;
    protected double balance;

    Account(int accNo, String holder, double balance) {
        this.accNo = accNo;
        this.holder = holder;
        this.balance = balance;
    }

    void deposit(double amt) {
        balance += amt;
        System.out.printf("Deposited. New balance: %.2f%n", balance);
    }

    boolean withdraw(double amt) {
        if (amt > balance) return false;
        balance -= amt;
        return true;
    }

    String type() {
        return "Account";
    }

    double interest() {
        return 0;
    }
}

class SavingsAccount extends Account {
    static final double MIN_BALANCE = 1000;

    SavingsAccount(int accNo, String holder, double balance) {
        super(accNo, holder, balance);
    }

    @Override
    boolean withdraw(double amt) {
        if (balance - amt < MIN_BALANCE) return false;
        return super.withdraw(amt);
    }

    @Override
    String type() {
        return "Savings";
    }

    @Override
    double interest() {
        return balance * 0.04;
    }
}

class CurrentAccount extends Account {
    static final double OVERDRAFT = 5000;

    CurrentAccount(int accNo, String holder, double balance) {
        super(accNo, holder, balance);
    }

    @Override
    boolean withdraw(double amt) {
        if (amt > balance + OVERDRAFT) return false;
        balance -= amt;
        return true;
    }

    @Override
    String type() {
        return "Current";
    }
}

class FixedDepositAccount extends Account {
    FixedDepositAccount(int accNo, String holder, double balance) {
        super(accNo, holder, balance);
    }

    @Override
    boolean withdraw(double amt) {
        return false;
    }

    @Override
    String type() {
        return "Fixed";
    }

    @Override
    double interest() {
        return balance * 0.07;
    }
}
