import java.util.*;

class Product {
    int id;
    String name;
    int quantity;
    double price;

    Product(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    void display() {
        System.out.println(id + "\t" + name + "\t"
                + quantity + "\t" + price);
    }
}

public class InventoryManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> products = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== SMART INVENTORY MANAGER =====");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product");
            System.out.println("3. Delete Product");
            System.out.println("4. Display Products");
            System.out.println("5. Sort by Price");
            System.out.println("6. Sort by Quantity");
            System.out.println("7. Search by Name");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter product ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter product name: ");
                    String name = sc.next();

                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();

                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();

                    products.add(new Product(id, name, quantity, price));
                    System.out.println("Product added successfully.");
                    break;

                case 2:
                    System.out.print("Enter product ID to update: ");
                    id = sc.nextInt();
                    boolean found = false;

                    for (Product product : products) {
                        if (product.id == id) {
                            System.out.print("Enter new name: ");
                            product.name = sc.next();

                            System.out.print("Enter new quantity: ");
                            product.quantity = sc.nextInt();

                            System.out.print("Enter new price: ");
                            product.price = sc.nextDouble();

                            found = true;
                            System.out.println("Product updated.");
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Product not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter product ID to delete: ");
                    id = sc.nextInt();
                    found = false;

                    for (int i = 0; i < products.size(); i++) {
                        if (products.get(i).id == id) {
                            products.remove(i);
                            found = true;
                            System.out.println("Product deleted.");
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Product not found.");
                    }
                    break;

                case 4:
                    System.out.println("ID\tName\tQuantity\tPrice");
                    for (Product product : products) {
                        product.display();
                    }
                    break;

                case 5:
                    products.sort(Comparator.comparingDouble(p -> p.price));
                    System.out.println("Products sorted by price:");
                    System.out.println("ID\tName\tQuantity\tPrice");
                    for (Product product : products) {
                        product.display();
                    }
                    break;

                case 6:
                    products.sort(Comparator.comparingInt(p -> p.quantity));
                    System.out.println("Products sorted by quantity:");
                    System.out.println("ID\tName\tQuantity\tPrice");
                    for (Product product : products) {
                        product.display();
                    }
                    break;

                case 7:
                    System.out.print("Enter product name to search: ");
                    name = sc.next();
                    found = false;

                    for (Product product : products) {
                        if (product.name.equalsIgnoreCase(name)) {
                            System.out.println("Product found:");
                            product.display();
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Product not found.");
                    }
                    break;

                case 8:
                    System.out.println("Exiting Inventory Manager.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 8);

        sc.close();
    }
}
