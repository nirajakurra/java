import java.util.*;

public class StudentMarksAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = sc.nextInt();

        int numberOfSubjects = 5;
        int[][] marks = new int[numberOfStudents][numberOfSubjects];
        boolean[] marksEntered = new boolean[numberOfStudents];

        int choice;

        do {
            System.out.println("\n===== STUDENT MARKS ANALYZER =====");
            System.out.println("1. Enter Marks");
            System.out.println("2. Display Marks");
            System.out.println("3. Analyze Student Marks");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    for (int i = 0; i < numberOfStudents; i++) {
                        System.out.println("\nEnter marks for Student " + (i + 1));

                        boolean validMarks = true;

                        for (int j = 0; j < numberOfSubjects; j++) {
                            System.out.print("Subject " + (j + 1) + ": ");
                            int mark = sc.nextInt();

                            if (mark < 0 || mark > 100) {
                                System.out.println("Marks must be between 0 and 100.");
                                validMarks = false;
                                break;
                            }

                            marks[i][j] = mark;
                        }

                        marksEntered[i] = validMarks;
                    }
                    System.out.println("Marks entry completed.");
                    break;

                case 2:
                    System.out.println("\nStudent Marks:");
                    for (int i = 0; i < numberOfStudents; i++) {
                        if (marksEntered[i]) {
                            System.out.print("Student " + (i + 1) + ": ");
                            for (int j = 0; j < numberOfSubjects; j++) {
                                System.out.print(marks[i][j] + " ");
                            }
                            System.out.println();
                        } else {
                            System.out.println("Student " + (i + 1)
                                    + ": Marks not entered or invalid.");
                        }
                    }
                    break;

                case 3:
                    for (int i = 0; i < numberOfStudents; i++) {
                        if (!marksEntered[i]) {
                            System.out.println("Enter valid marks for Student "
                                    + (i + 1) + " first.");
                            continue;
                        }

                        int total = 0;
                        int highest = marks[i][0];
                        int lowest = marks[i][0];

                        for (int j = 0; j < numberOfSubjects; j++) {
                            total = total + marks[i][j];

                            if (marks[i][j] > highest) {
                                highest = marks[i][j];
                            }

                            if (marks[i][j] < lowest) {
                                lowest = marks[i][j];
                            }
                        }

                        double average = total / (double) numberOfSubjects;

                        System.out.println("\nStudent " + (i + 1));
                        System.out.println("Total: " + total);
                        System.out.println("Average: " + average);
                        System.out.println("Highest Marks: " + highest);
                        System.out.println("Lowest Marks: " + lowest);

                        if (average >= 75) {
                            System.out.println("Result: Distinction");
                        } else if (average >= 40) {
                            System.out.println("Result: Pass");
                        } else {
                            System.out.println("Result: Fail");
                        }
                    }
                    break;

                case 4:
                    System.out.println("Exiting Student Marks Analyzer.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 4);

        sc.close();
    }
}
