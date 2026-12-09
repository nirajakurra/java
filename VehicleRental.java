import java.util.*;

interface Rentable {
    double calculateRent(int hours);
}

abstract class Vehicle implements Rentable {
    String vehicleName;
    String vehicleNumber;

    Vehicle(String vehicleName, String vehicleNumber) {
        this.vehicleName = vehicleName;
        this.vehicleNumber = vehicleNumber;
    }
}

class Car extends Vehicle {
    Car(String number) {
        super("Car", number);
    }

    public double calculateRent(int hours) {
        return hours * 200;
    }
}

class Bike extends Vehicle {
    Bike(String number) {
        super("Bike", number);
    }

    public double calculateRent(int hours) {
        return hours * 100;
    }
}

class Truck extends Vehicle {
    Truck(String number) {
        super("Truck", number);
    }

    public double calculateRent(int hours) {
        return hours * 300;
    }
}

public class VehicleRental {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== VEHICLE RENTAL SYSTEM =====");
            System.out.println("1. Rent a Car (Rs. 200 per hour)");
            System.out.println("2. Rent a Bike (Rs. 100 per hour)");
            System.out.println("3. Rent a Truck (Rs. 300 per hour)");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 3) {
                System.out.print("Enter customer name: ");
                String customerName = sc.next();

                System.out.print("Enter vehicle number: ");
                String number = sc.next();

                System.out.print("Enter rental hours: ");
                int hours = sc.nextInt();

                if (hours <= 0) {
                    System.out.println("Rental hours must be greater than zero.");
                    continue;
                }

                Vehicle vehicle;

                if (choice == 1) {
                    vehicle = new Car(number);
                } else if (choice == 2) {
                    vehicle = new Bike(number);
                } else {
                    vehicle = new Truck(number);
                }

                double rent = vehicle.calculateRent(hours);

                System.out.println("\n===== CUSTOMER INVOICE =====");
                System.out.println("Customer Name: " + customerName);
                System.out.println("Vehicle Type: " + vehicle.vehicleName);
                System.out.println("Vehicle Number: " + vehicle.vehicleNumber);
                System.out.println("Rental Hours: " + hours);
                System.out.println("Total Rent: Rs. " + rent);

            } else if (choice == 4) {
                System.out.println("Exiting Vehicle Rental System.");
            } else {
                System.out.println("Invalid choice.");
            }
        } while (choice != 4);

        sc.close();
    }
}
