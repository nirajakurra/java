import java.util.*;
import java.io.*;

class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

public class HospitalPatientManager {

    static void addPatient(Scanner sc) {
        try {
            System.out.print("Enter patient ID: ");
            int id = sc.nextInt();

            System.out.print("Enter patient name: ");
            String name = sc.next();

            System.out.print("Enter patient age: ");
            int age = sc.nextInt();

            if (age <= 0 || age > 120) {
                throw new InvalidAgeException("Age must be between 1 and 120.");
            }

            System.out.print("Enter disease: ");
            String disease = sc.next();

            // Append patient details to the file
            try (FileWriter writer = new FileWriter("patients.txt", true)) {
                writer.write(id + " " + name + " " + age + " "
                        + disease + "\n");
            }

            System.out.println("Patient record saved successfully.");

        } catch (InvalidAgeException e) {
            System.out.println("Invalid patient data: " + e.getMessage());

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }

    static void displayPatients() {
        System.out.println("\n===== PATIENT RECORDS =====");

        try (BufferedReader reader =
                     new BufferedReader(new FileReader("patients.txt"))) {
            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (FileNotFoundException e) {
            System.out.println("No patient records found yet.");
        } catch (IOException e) {
            System.out.println("Error reading patient records.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== HOSPITAL PATIENT RECORD MANAGER =====");
            System.out.println("1. Add Patient");
            System.out.println("2. Display Patient Records");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addPatient(sc);
                    break;

                case 2:
                    displayPatients();
                    break;

                case 3:
                    System.out.println("Exiting Patient Record Manager.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 3);

        sc.close();
    }
}
