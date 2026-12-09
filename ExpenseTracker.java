import java.util.*;

public class ExpenseTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] dailyExpenses = new int[5];
        String[] categories = {"Food", "Travel", "Shopping", "Other"};
        int[] categoryTotals = new int[4];

        int choice;

        do {
            System.out.println("\n===== PERSONAL FINANCE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. Display Daily Expenses");
            System.out.println("3. Display Category-wise Total");
            System.out.println("4. Show Highest and Lowest Expense Day");
            System.out.println("5. Show Total Expense");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter day number (1 to 5): ");
                    int day = sc.nextInt();

                    if (day < 1 || day > 5) {
                        System.out.println("Invalid day number.");
                        break;
                    }

                    System.out.println("Choose category:");
                    for (int i = 0; i < categories.length; i++) {
                        System.out.println((i + 1) + ". " + categories[i]);
                    }

                    System.out.print("Enter category choice: ");
                    int categoryChoice = sc.nextInt();

                    if (categoryChoice < 1 || categoryChoice > 4) {
                        System.out.println("Invalid category.");
                        break;
                    }

                    System.out.print("Enter expense amount: Rs. ");
                    int amount = sc.nextInt();

                    if (amount < 0) {
                        System.out.println("Expense cannot be negative.");
                        break;
                    }

                    dailyExpenses[day - 1] =
                            dailyExpenses[day - 1] + amount;
                    categoryTotals[categoryChoice - 1] =
                            categoryTotals[categoryChoice - 1] + amount;

                    System.out.println("Expense added successfully.");
                    break;

                case 2:
                    System.out.println("\nDaily Expenses:");
                    for (int i = 0; i < dailyExpenses.length; i++) {
                        System.out.println("Day " + (i + 1) + ": Rs. "
                                + dailyExpenses[i]);
                    }
                    break;

                case 3:
                    System.out.println("\nCategory-wise Expenses:");
                    for (int i = 0; i < categories.length; i++) {
                        System.out.println(categories[i] + ": Rs. "
                                + categoryTotals[i]);
                    }
                    break;

                case 4:
                    int highest = dailyExpenses[0];
                    int lowest = dailyExpenses[0];
                    int highestDay = 1;
                    int lowestDay = 1;

                    for (int i = 1; i < dailyExpenses.length; i++) {
                        if (dailyExpenses[i] > highest) {
                            highest = dailyExpenses[i];
                            highestDay = i + 1;
                        }

                        if (dailyExpenses[i] < lowest) {
                            lowest = dailyExpenses[i];
                            lowestDay = i + 1;
                        }
                    }

                    System.out.println("Highest expense: Day " + highestDay
                            + " = Rs. " + highest);
                    System.out.println("Lowest expense: Day " + lowestDay
                            + " = Rs. " + lowest);
                    break;

                case 5:
                    int total = 0;
                    for (int expense : dailyExpenses) {
                        total = total + expense;
                    }
                    System.out.println("Total Expense: Rs. " + total);
                    break;

                case 6:
                    System.out.println("Exiting Personal Finance Tracker.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}