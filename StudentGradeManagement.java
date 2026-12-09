import java.util.*;

class Student {
    int rollNumber;
    String name;
    int[] marks = new int[3];
    int total;
    double average;
    String grade;

    Student(int rollNumber, String name, int[] marks) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.marks = marks;
    }

    void calculateResult() {
        total = 0;

        for (int i = 0; i < marks.length; i++) {
            total = total + marks[i];
        }

        average = total / 3.0;

        if (average >= 75) {
            grade = "A";
        } else if (average >= 60) {
            grade = "B";
        } else if (average >= 40) {
            grade = "C";
        } else {
            grade = "Fail";
        }
    }

    void display() {
        System.out.println(rollNumber + "\t" + name + "\t"
                + total + "\t" + average + "\t" + grade);
    }
}

public class StudentGradeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE MANAGEMENT =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Student Results");
            System.out.println("3. Display Rank List");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter roll number: ");
                    int roll = sc.nextInt();

                    System.out.print("Enter student name: ");
                    String name = sc.next();

                    int[] marks = new int[3];

                    for (int i = 0; i < 3; i++) {
                        System.out.print("Enter marks for Subject "
                                + (i + 1) + ": ");
                        marks[i] = sc.nextInt();
                    }

                    Student student = new Student(roll, name, marks);
                    student.calculateResult();
                    students.add(student);

                    System.out.println("Student added successfully.");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No student records available.");
                    } else {
                        System.out.println("Roll\tName\tTotal\tAverage\tGrade");
                        for (Student s : students) {
                            s.display();
                        }
                    }
                    break;

                case 3:
                    if (students.isEmpty()) {
                        System.out.println("No student records available.");
                        break;
                    }

                    // Arrange students in descending order of total marks
                    for (int i = 0; i < students.size() - 1; i++) {
                        for (int j = i + 1; j < students.size(); j++) {
                            if (students.get(i).total < students.get(j).total) {
                                Student temp = students.get(i);
                                students.set(i, students.get(j));
                                students.set(j, temp);
                            }
                        }
                    }

                    System.out.println("\n===== STUDENT RANK LIST =====");
                    System.out.println("Rank\tRoll\tName\tTotal\tAverage\tGrade");

                    for (int i = 0; i < students.size(); i++) {
                        Student s = students.get(i);
                        System.out.println((i + 1) + "\t" + s.rollNumber
                                + "\t" + s.name + "\t" + s.total
                                + "\t" + s.average + "\t" + s.grade);
                    }
                    break;

                case 4:
                    System.out.println("Exiting Student Grade Management.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 4);

        sc.close();
    }
}
