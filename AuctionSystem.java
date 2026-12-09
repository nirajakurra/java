import java.util.*;
import java.util.concurrent.*;

class Bid {
    String bidderName;
    int amount;
    String timestamp;

    Bid(String bidderName, int amount) {
        this.bidderName = bidderName;
        this.amount = amount;
        this.timestamp = new Date().toString();
    }

    void display() {
        System.out.println("Bidder: " + bidderName
                + ", Amount: Rs. " + amount
                + ", Time: " + timestamp);
    }
}

class Auction {
    // This collection can safely be used by multiple threads
    List<Bid> bids = new CopyOnWriteArrayList<>();

    synchronized void placeBid(String name, int amount) {
        Bid bid = new Bid(name, amount);
        bids.add(bid);
        System.out.println(name + " placed a bid of Rs. " + amount);
    }

    void displayBids() {
        if (bids.isEmpty()) {
            System.out.println("No bids available.");
            return;
        }

        System.out.println("\n===== ALL BIDS =====");
        for (Bid bid : bids) {
            bid.display();
        }
    }

    void showWinner() {
        if (bids.isEmpty()) {
            System.out.println("No bids have been placed.");
            return;
        }

        Bid winner = bids.get(0);

        // Find the bid with the highest amount
        for (int i = 1; i < bids.size(); i++) {
            if (bids.get(i).amount > winner.amount) {
                winner = bids.get(i);
            }
        }

        System.out.println("\n===== AUCTION WINNER =====");
        System.out.println("Winner: " + winner.bidderName);
        System.out.println("Winning Bid: Rs. " + winner.amount);
        System.out.println("Timestamp: " + winner.timestamp);
    }
}

public class AuctionSystem {

    static void waitForBids(ArrayList<Future<?>> tasks) {
        for (Future<?> task : tasks) {
            try {
                task.get();
            } catch (Exception e) {
                System.out.println("Error processing bid: " + e.getMessage());
            }
        }

        tasks.clear();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Auction auction = new Auction();

        ExecutorService executor = Executors.newFixedThreadPool(3);
        ArrayList<Future<?>> tasks = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== REAL-TIME AUCTION SYSTEM =====");
            System.out.println("1. Place Bid");
            System.out.println("2. Display All Bids");
            System.out.println("3. Display Winning Bid");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter bidder name: ");
                    String name = sc.next();

                    System.out.print("Enter bid amount: Rs. ");
                    int amount = sc.nextInt();

                    if (amount <= 0) {
                        System.out.println("Bid amount must be positive.");
                        break;
                    }

                    // Submit each bid as a separate task
                    Future<?> task = executor.submit(
                            () -> auction.placeBid(name, amount));
                    tasks.add(task);

                    System.out.println("Bid submitted for processing.");
                    break;

                case 2:
                    waitForBids(tasks);
                    auction.displayBids();
                    break;

                case 3:
                    waitForBids(tasks);
                    auction.showWinner();
                    break;

                case 4:
                    executor.shutdown();
                    waitForBids(tasks);

                    try {
                        executor.awaitTermination(1, TimeUnit.MINUTES);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }

                    auction.displayBids();
                    auction.showWinner();
                    System.out.println("Exiting Auction System.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 4);

        sc.close();
    }
}
