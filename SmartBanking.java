
import java.util.Scanner;

class BankAccount {
    int balance;

    BankAccount(int balance) {
        this.balance = balance;
    }

    void deposit(int amount) {
        int b = balance;
        Thread.yield();
        balance = b + amount;
    }

    void withdraw(int amount) {
        int b = balance;
        Thread.yield();
        if (b >= amount)
            balance = b - amount;
    }

    synchronized void depositSync(int amount) {
        balance += amount;
    }

    synchronized void withdrawSync(int amount) {
        if (balance >= amount)
            balance -= amount;
    }
}

class Customer extends Thread {
    BankAccount account;
    int choice, amount;
    boolean sync;

    Customer(BankAccount a, int c, int amt, boolean s) {
        account = a;
        choice = c;
        amount = amt;
        sync = s;
    }

    public void run() {
        if (sync) {
            if (choice == 1)
                account.depositSync(amount);
            else
                account.withdrawSync(amount);
        } else {
            if (choice == 1)
                account.deposit(amount);
            else
                account.withdraw(amount);
        }
    }
}

public class SmartBanking {

    static int runTest(int balance, int[] choices,
                       int[] amounts, boolean sync)
                       throws InterruptedException {

        BankAccount account = new BankAccount(balance);
        Customer[] customers = new Customer[choices.length];

        for (int i = 0; i < choices.length; i++)
            customers[i] = new Customer(account, choices[i],
                                        amounts[i], sync);

        for (Customer c : customers)
            c.start();

        for (Customer c : customers)
            c.join();

        return account.balance;
    }

    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Initial Balance: ");
        int balance = sc.nextInt();

        System.out.print("Enter Number of Customers: ");
        int n = sc.nextInt();

        if (balance < 0 || n <= 0) {
            System.out.println("Invalid Input!");
            sc.close();
            return;
        }

        int[] choices = new int[n];
        int[] amounts = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nCustomer " + (i + 1));
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.print("Enter Choice: ");
            choices[i] = sc.nextInt();

            if (choices[i] != 1 && choices[i] != 2) {
                System.out.println("Invalid Choice!");
                i--;
                continue;
            }

            System.out.print("Enter Amount: ");
            amounts[i] = sc.nextInt();

            if (amounts[i] <= 0) {
                System.out.println("Invalid Amount!");
                i--;
                continue;
            }
        }

        int choice;

        do {
            System.out.println("\n===== SMART BANKING SIMULATOR =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display Balance");
            System.out.println("4. Compare Without Synchronization");
            System.out.println("5. Compare With Synchronization");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Deposit Amount: ");
                    int d = sc.nextInt();
                    if (d > 0) {
                        Customer c = new Customer(
                            new BankAccount(balance), 1, d, true);
                        c.start();
                        c.join();
                        balance += d;
                        System.out.println("Deposit Successful!");
                    } else {
                        System.out.println("Invalid Amount!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Withdrawal Amount: ");
                    int w = sc.nextInt();
                    if (w > 0 && w <= balance) {
                        Customer c = new Customer(
                            new BankAccount(balance), 2, w, true);
                        c.start();
                        c.join();
                        balance -= w;
                        System.out.println("Withdrawal Successful!");
                    } else {
                        System.out.println("Invalid Amount or Insufficient Balance!");
                    }
                    break;

                case 3:
                    System.out.println("Current Balance: Rs. " + balance);
                    break;

                case 4:
                    System.out.println("\nWithout Synchronization:");
                    System.out.println("Final Balance: Rs. " +
                        runTest(balance, choices, amounts, false));
                    break;

                case 5:
                    System.out.println("\nWith Synchronization:");
                    System.out.println("Final Balance: Rs. " +
                        runTest(balance, choices, amounts, true));
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}

