/*
 * Main.java
 *
 * The entry point of the Student Management System.
 * It shows a menu in a loop (while + switch) and calls the right
 * operation based on the user's choice.
 *
 * Concepts demonstrated:
 *   - Loops & conditionals : menu loop, switch statement, if/else
 *   - Classes & objects    : StudentManager and Student objects
 *   - Exception handling   : InputMismatchException, NumberFormatException,
 *                            IllegalArgumentException
 *   - Polymorphism         : a Student is used through a Person reference
 *   - File handling        : records are loaded on start-up and saved
 *                            after every change (see StudentManager)
 *
 * Run with:  javac -d out src/*.java   then   java -cp out Main
 */
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    // Records are stored in this file so data survives a restart
    private static final String DATA_FILE = "data/students.txt";

    private static Scanner scanner = new Scanner(System.in);
    private static StudentManager manager = new StudentManager(DATA_FILE);

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("        STUDENT MANAGEMENT SYSTEM (Java)");
        System.out.println("==================================================");

        // Load previously saved records (if any) before showing the menu
        manager.loadStudentsFromFile();
        System.out.println("Loaded " + manager.getStudentCount() + " student record(s).\n");

        boolean exit = false;
        while (!exit) { // menu loop: keeps running until the user chooses Exit
            displayMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    viewMarksAndGrades();
                    break;
                case 7:
                    manager.saveStudentsToFile();
                    System.out.println("All records saved. Goodbye!");
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid choice! Please enter a number between 1 and 7.\n");
            }
        }
        scanner.close();
    }

    // ----- Menu -----

    private static void displayMenu() {
        System.out.println("---------- MAIN MENU ----------");
        System.out.println("1. Add New Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by Registration Number");
        System.out.println("4. Update Student Details");
        System.out.println("5. Delete Student Record");
        System.out.println("6. View Marks and Grades");
        System.out.println("7. Save and Exit");
        System.out.println("-------------------------------");
    }

    // ----- Feature 1: Add a new student -----

    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");

        String regNo = readNonEmptyString("Enter Registration Number (e.g. STU001): ");

        // Do not allow two students with the same registration number
        if (manager.searchByRegistrationNumber(regNo) != null) {
            System.out.println("A student with registration number " + regNo + " already exists!\n");
            return;
        }

        String name = readNonEmptyString("Enter Full Name: ");
        String dob = readNonEmptyString("Enter Date of Birth (DD-MM-YYYY): ");
        String email = readNonEmptyString("Enter Email: ");
        String phone = readNonEmptyString("Enter Phone Number: ");
        String course = readNonEmptyString("Enter Course (e.g. B.Tech CSE): ");
        int year = readInt("Enter Year of Study: ");
        double marks = readMarks("Enter Marks (0-100): ");

        // Create the object using the Student constructor
        Student student = new Student(regNo, name, dob, email, phone, course, year, marks);

        if (manager.addStudent(student)) {
            manager.saveStudentsToFile(); // save immediately so data is not lost
            System.out.println("Student added successfully!\n");
        } else {
            System.out.println("Could not add the student. Registration number already exists.\n");
        }
    }

    // ----- Feature 2: View all students -----

    private static void viewAllStudents() {
        System.out.println("\n--- All Students ---");

        if (manager.getStudentCount() == 0) {
            System.out.println("No student records found.\n");
            return;
        }

        // Simple table header
        System.out.printf("%-10s %-22s %-16s %-6s %-8s%n", "Reg. No", "Name", "Course", "Year", "Marks");
        System.out.println("--------------------------------------------------------------------------------");

        for (Student student : manager.getAllStudents()) { // for-each loop
            System.out.printf("%-10s %-22s %-16s %-6d %-8.1f%n",
                    student.getRegistrationNumber(),
                    student.getName(),
                    student.getCourse(),
                    student.getYear(),
                    student.getMarks());
        }
        System.out.println("Total students: " + manager.getStudentCount() + "\n");
    }

    // ----- Feature 3: Search by registration number -----

    private static void searchStudent() {
        System.out.println("\n--- Search Student ---");
        String regNo = readNonEmptyString("Enter Registration Number: ");

        Student student = manager.searchByRegistrationNumber(regNo);

        if (student == null) {
            System.out.println("No student found with registration number " + regNo + ".\n");
        } else {
            // POLYMORPHISM: the Student object is used through a Person reference,
            // so getRole() and displayInfo() call the Student versions.
            Person person = student;
            System.out.println("\nStudent found! Role: " + person.getRole());
            person.displayInfo();
            System.out.println();
        }
    }

    // ----- Feature 4: Update student details -----

    private static void updateStudent() {
        System.out.println("\n--- Update Student Details ---");
        String regNo = readNonEmptyString("Enter Registration Number to update: ");

        Student student = manager.searchByRegistrationNumber(regNo);
        if (student == null) {
            System.out.println("No student found with registration number " + regNo + ".\n");
            return;
        }

        System.out.println("Current details:");
        student.displayInfo();
        System.out.println("\nEnter new values (just press Enter to keep the current value):");

        String newName = readString("New Name [" + student.getName() + "]: ");
        String newCourse = readString("New Course [" + student.getCourse() + "]: ");

        int newYear = student.getYear();
        String yearInput = readString("New Year [" + student.getYear() + "]: ");
        if (!yearInput.isEmpty()) {
            try {
                newYear = Integer.parseInt(yearInput);
            } catch (NumberFormatException e) {
                System.out.println("Invalid year '" + yearInput + "'. Keeping current year.");
            }
        }

        double newMarks = student.getMarks();
        String marksInput = readString("New Marks [" + student.getMarks() + "]: ");
        if (!marksInput.isEmpty()) {
            try {
                newMarks = Double.parseDouble(marksInput);
                if (newMarks < 0 || newMarks > 100) {
                    throw new IllegalArgumentException("Marks must be between 0 and 100.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid marks '" + marksInput + "'. Keeping current marks.");
                newMarks = student.getMarks();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage() + " Keeping current marks.");
                newMarks = student.getMarks();
            }
        }

        if (manager.updateStudent(regNo, newName, newCourse, newYear, newMarks)) {
            manager.saveStudentsToFile();
            System.out.println("Student details updated successfully!\n");
        } else {
            System.out.println("Could not update the student.\n");
        }
    }

    // ----- Feature 5: Delete a student record -----

    private static void deleteStudent() {
        System.out.println("\n--- Delete Student Record ---");
        String regNo = readNonEmptyString("Enter Registration Number to delete: ");

        Student student = manager.searchByRegistrationNumber(regNo);
        if (student == null) {
            System.out.println("No student found with registration number " + regNo + ".\n");
            return;
        }

        System.out.println("You are about to delete:");
        student.displayInfo();

        // Ask for confirmation before deleting (conditional statement)
        String answer = readString("Are you sure you want to delete this record? (y/n): ");
        if (answer.equalsIgnoreCase("y")) {
            if (manager.deleteStudent(regNo)) {
                manager.saveStudentsToFile();
                System.out.println("Student record deleted successfully!\n");
            } else {
                System.out.println("Could not delete the student.\n");
            }
        } else {
            System.out.println("Deletion cancelled.\n");
        }
    }

    // ----- Feature 6: Marks and grades -----

    private static void viewMarksAndGrades() {
        System.out.println("\n--- Marks and Grades ---");

        if (manager.getStudentCount() == 0) {
            System.out.println("No student records found.\n");
            return;
        }

        System.out.printf("%-10s %-22s %-8s %-6s %-8s%n", "Reg. No", "Name", "Marks", "Grade", "Status");
        System.out.println("--------------------------------------------------------------------------------");

        for (Student student : manager.getAllStudents()) {
            System.out.printf("%-10s %-22s %-8.1f %-6s %-8s%n",
                    student.getRegistrationNumber(),
                    student.getName(),
                    student.getMarks(),
                    student.calculateGrade(),
                    student.isPass() ? "Pass" : "Fail");
        }

        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf("Class Average : %.2f%n", manager.calculateClassAverage());

        Student top = manager.getTopStudent();
        if (top != null) {
            System.out.println("Top Student   : " + top.getName()
                    + " (" + top.getRegistrationNumber() + ") with " + top.getMarks() + " marks");
        }
        System.out.println();
    }

    // ----- Input helper methods (with exception handling) -----

    /** Reads a whole line of text (may be empty). */
    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /** Reads a line of text and keeps asking until something is typed. */
    private static String readNonEmptyString(String prompt) {
        String input;
        do {
            input = readString(prompt);
            if (input.isEmpty()) {
                System.out.println("This field cannot be empty. Please try again.");
            }
        } while (input.isEmpty());
        return input;
    }

    /** Reads an integer, re-asking if the user types something else. */
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = scanner.nextInt();
                scanner.nextLine(); // consume the end-of-line after the number
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a whole number.");
                scanner.nextLine(); // clear the bad input so the loop can continue
            }
        }
    }

    /** Reads a decimal number, re-asking if the user types something else. */
    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = scanner.nextDouble();
                scanner.nextLine(); // consume the end-of-line after the number
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine(); // clear the bad input so the loop can continue
            }
        }
    }

    /** Reads marks and keeps asking until a value between 0 and 100 is given. */
    private static double readMarks(String prompt) {
        while (true) {
            double marks = readDouble(prompt);
            if (marks >= 0 && marks <= 100) {
                return marks;
            }
            System.out.println("Marks must be between 0 and 100. Please try again.");
        }
    }
}
