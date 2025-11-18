import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Base class as per "Student inherits Person"
class Person {
    protected String name;

    public Person() {
        // default
    }

    public Person(String name) {
        this.name = name;
    }
}

// Student class with fields, constructors, and required methods
class Student extends Person {
    private int rollNo;
    private String course;
    private double marks;
    private char grade;

    public Student() {
        // default constructor
    }

    public Student(int rollNo, String name, String course, double marks) {
        super(name);
        this.rollNo = rollNo;
        this.course = course;
        this.marks = marks;
        calculateGrade();
    }

    // Take input from user and set details (basic validation included)
    public void inputDetails(Scanner sc) {
        System.out.print("Enter Roll No: ");
        this.rollNo = readInt(sc);

        System.out.print("Enter Name: ");
        sc.nextLine(); // clear newline
        this.name = sc.nextLine().trim();

        System.out.print("Enter Course: ");
        this.course = sc.nextLine().trim();

        System.out.print("Enter Marks: ");
        this.marks = readDouble(sc);

        // Validate marks range 0–100
        if (this.marks < 0 || this.marks > 100) {
            System.out.println("Invalid marks! Please enter a value between 0 and 100.");
            // Ask once more (kept simple; could loop, but this is enough for lab)
            System.out.print("Re-enter Marks: ");
            this.marks = readDouble(sc);
            if (this.marks < 0 || this.marks > 100) {
                System.out.println("Marks still invalid. Setting marks to 0.");
                this.marks = 0;
            }
        }

        calculateGrade();
    }

    // Display all student details
    public void displayDetails() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
        System.out.println(); // spacing
    }

    // Grade calculation: A, B, C, D (you can tune ranges if needed)
    public void calculateGrade() {
        if (marks >= 85) {
            grade = 'A';
        } else if (marks >= 70) {
            grade = 'B';
        } else if (marks >= 50) {
            grade = 'C';
        } else {
            grade = 'D';
        }
    }

    // Small helpers to avoid Scanner input glitches
    private int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid integer: ");
            sc.next();
        }
        return sc.nextInt();
    }

    private double readDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.print("Please enter a valid number: ");
            sc.next();
        }
        return sc.nextDouble();
    }
}

// Main application with a simple menu and ArrayList
public class StudentRecordApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Student> students = new ArrayList<>();
        int choice;

        do {
            printMenu();
            choice = readChoice(sc);

            switch (choice) {
                case 1:
                    // Add Student
                    Student s = new Student();
                    s.inputDetails(sc);
                    students.add(s);
                    break;

                case 2:
                    // Display All Students
                    if (students.isEmpty()) {
                        System.out.println("No student records found.\n");
                    } else {
                        for (Student st : students) {
                            st.displayDetails();
                        }
                    }
                    break;

                case 3:
                    // Exit
                    System.out.println("Exiting the application. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.\n");
            }

        } while (choice != 3);

        sc.close();
    }

    private static void printMenu() {
        System.out.println("Student Record Menu");
        System.out.println("1. Add Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
    }

    private static int readChoice(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid choice (1-3): ");
            sc.next();
        }
        return sc.nextInt();
    }
}
