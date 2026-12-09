import java.util.*;
import java.util.stream.*;

class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String toString() {
        return id + " " + name + " " + department + " Rs. " + salary;
    }
}

public class EmployeeDataInsights {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> employees = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== EMPLOYEE DATA INSIGHTS =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Average Salary by Department");
            System.out.println("4. Department with Highest and Lowest Headcount");
            System.out.println("5. Filter Employees by Salary");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter employee ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter employee name: ");
                    String name = sc.next();

                    System.out.print("Enter department: ");
                    String department = sc.next();

                    System.out.print("Enter salary: ");
                    double salary = sc.nextDouble();

                    employees.add(new Employee(id, name, department, salary));
                    System.out.println("Employee added successfully.");
                    break;

                case 2:
                    if (employees.isEmpty()) {
                        System.out.println("No employee records available.");
                    } else {
                        employees.stream().forEach(System.out::println);
                    }
                    break;

                case 3:
                    if (employees.isEmpty()) {
                        System.out.println("No employee records available.");
                        break;
                    }

                    Map<String, Double> averageSalary =
                            employees.stream().collect(
                                    Collectors.groupingBy(
                                            e -> e.department,
                                            Collectors.averagingDouble(e -> e.salary)
                                    )
                            );

                    System.out.println("Average salary by department:");
                    averageSalary.forEach((dept, average) ->
                            System.out.println(dept + ": Rs. " + average));
                    break;

                case 4:
                    if (employees.isEmpty()) {
                        System.out.println("No employee records available.");
                        break;
                    }

                    Map<String, Long> departmentCount =
                            employees.stream().collect(
                                    Collectors.groupingBy(
                                            e -> e.department,
                                            Collectors.counting()
                                    )
                            );

                    String highestDepartment = "";
                    String lowestDepartment = "";
                    long highestCount = Long.MIN_VALUE;
                    long lowestCount = Long.MAX_VALUE;

                    for (String dept : departmentCount.keySet()) {
                        long count = departmentCount.get(dept);

                        if (count > highestCount) {
                            highestCount = count;
                            highestDepartment = dept;
                        }

                        if (count < lowestCount) {
                            lowestCount = count;
                            lowestDepartment = dept;
                        }
                    }

                    System.out.println("Highest headcount: "
                            + highestDepartment + " (" + highestCount + ")");
                    System.out.println("Lowest headcount: "
                            + lowestDepartment + " (" + lowestCount + ")");
                    break;

                case 5:
                    System.out.print("Enter salary threshold: ");
                    double threshold = sc.nextDouble();

                    System.out.println("Employees earning above " + threshold + ":");
                    employees.stream()
                            .filter(e -> e.salary > threshold)
                            .forEach(System.out::println);
                    break;

                case 6:
                    System.out.println("Exiting Employee Data Insights.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 6);

        sc.close();
    }
}
