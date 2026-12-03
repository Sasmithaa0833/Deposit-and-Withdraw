import java.util.Scanner;

class BankAccount {
    private int accountNo;
    private String name;
    private double balance;
    static int accountCount = 0;

    BankAccount(int accountNo, String name, double balance) {
        this.accountNo = accountNo;
        this.name = name;
        this.balance = balance;
        accountCount++;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amount;
        }
    }

    void display() {
        System.out.println(accountNo + " " + name + " Balance: " + balance);
    }
}

public class BankingTransaction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankAccount[] accounts = {
            new BankAccount(101, "Anu", 5000),
            new BankAccount(102, "Bala", 3000)
        };

        accounts[0].deposit(1500);
        accounts[1].withdraw(500);

        System.out.println("ACCOUNT DETAILS");
        for (BankAccount a : accounts) {
            a.display();
        }

        System.out.println("Total accounts: " + BankAccount.accountCount);
        sc.close();
    }
}
