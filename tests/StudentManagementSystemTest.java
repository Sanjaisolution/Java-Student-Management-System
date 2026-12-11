/*
 * StudentManagementSystemTest.java
 *
 * A simple test program for the Student Management System.
 * It does NOT need JUnit or any external library - plain Java only.
 *
 * How to run (from the project root):
 *   javac -d out src/*.java
 *   javac -cp out -d out-test tests/*.java
 *   java -cp out:out-test StudentManagementSystemTest      (Linux / macOS)
 *   java -cp "out;out-test" StudentManagementSystemTest    (Windows)
 *
 * It checks every feature: add, view, search, update, delete, grades,
 * exception handling, inheritance/polymorphism and file persistence.
 */
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class StudentManagementSystemTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("   STUDENT MANAGEMENT SYSTEM - TEST SUITE");
        System.out.println("==============================================\n");

        testGradeCalculation();
        testInvalidMarksThrowException();
        testAddAndViewAll();
        testDuplicateRegistrationNumberRejected();
        testSearchByRegistrationNumber();
        testUpdateStudent();
        testDeleteStudent();
        testClassStatistics();
        testInheritanceAndPolymorphism();
        testFileStringRoundTrip();
        testFilePersistence();
        testInvalidRecordsAreSkipped();

        System.out.println("\n==============================================");
        System.out.println("   RESULT: " + passed + " passed, " + failed + " failed");
        System.out.println("==============================================");

        // Exit with an error code if any test failed (useful for CI)
        if (failed > 0) {
            System.exit(1);
        }
    }

    // ----- Individual tests -----

    private static void testGradeCalculation() {
        System.out.println("[TEST] Grade calculation (A/B/C/D/F boundaries)");
        check("100 marks -> A", gradeOf(100) .equals("A"));
        check("90 marks  -> A", gradeOf(90).equals("A"));
        check("89.99     -> B", gradeOf(89.99).equals("B"));
        check("80 marks  -> B", gradeOf(80).equals("B"));
        check("70 marks  -> C", gradeOf(70).equals("C"));
        check("60 marks  -> D", gradeOf(60).equals("D"));
        check("59.99     -> F", gradeOf(59.99).equals("F"));
        check("0 marks   -> F", gradeOf(0).equals("F"));
        check("60 marks is a pass", sample(60).isPass());
        check("59.99 marks is a fail", !sample(59.99).isPass());
        System.out.println();
    }

    private static void testInvalidMarksThrowException() {
        System.out.println("[TEST] Exception handling for invalid marks");
        boolean threwNegative = false;
        boolean threwTooHigh = false;

        try {
            sample(-1);
        } catch (IllegalArgumentException e) {
            threwNegative = true;
        }
        try {
            sample(101);
        } catch (IllegalArgumentException e) {
            threwTooHigh = true;
        }

        check("marks -1 throws IllegalArgumentException", threwNegative);
        check("marks 101 throws IllegalArgumentException", threwTooHigh);
        System.out.println();
    }

    private static void testAddAndViewAll() {
        System.out.println("[TEST] Add student and view all students");
        StudentManager manager = newManager("build/test-add.txt");

        boolean added = manager.addStudent(sample("STU001", "Arjun Kumar", 88));
        check("addStudent() returns true for a new student", added);
        check("student count is 1", manager.getStudentCount() == 1);

        manager.addStudent(sample("STU002", "Priya Sharma", 92));
        manager.addStudent(sample("STU003", "Rahul Verma", 55));
        check("student count is 3", manager.getStudentCount() == 3);

        ArrayList<Student> all = manager.getAllStudents();
        check("getAllStudents() returns 3 students", all.size() == 3);
        check("first student is Arjun Kumar", all.get(0).getName().equals("Arjun Kumar"));
        System.out.println();
    }

    private static void testDuplicateRegistrationNumberRejected() {
        System.out.println("[TEST] Duplicate registration numbers are rejected");
        StudentManager manager = newManager("build/test-duplicate.txt");
        manager.addStudent(sample("STU001", "Arjun Kumar", 88));

        boolean addedAgain = manager.addStudent(sample("STU001", "Someone Else", 70));
        check("adding a duplicate reg. number returns false", !addedAgain);
        check("student count stays 1", manager.getStudentCount() == 1);
        System.out.println();
    }

    private static void testSearchByRegistrationNumber() {
        System.out.println("[TEST] Search by registration number");
        StudentManager manager = newManager("build/test-search.txt");
        manager.addStudent(sample("STU001", "Arjun Kumar", 88));
        manager.addStudent(sample("STU002", "Priya Sharma", 92));

        Student found = manager.searchByRegistrationNumber("STU002");
        check("found student with STU002", found != null);
        check("found student is Priya Sharma", found != null && found.getName().equals("Priya Sharma"));
        check("search is case-insensitive", manager.searchByRegistrationNumber("stu001") != null);
        check("unknown reg. number returns null", manager.searchByRegistrationNumber("STU999") == null);
        System.out.println();
    }

    private static void testUpdateStudent() {
        System.out.println("[TEST] Update student details");
        StudentManager manager = newManager("build/test-update.txt");
        manager.addStudent(sample("STU001", "Arjun Kumar", 88));

        boolean updated = manager.updateStudent("STU001", "Arjun K.", "B.Tech IT", 3, 75.5);
        check("updateStudent() returns true for an existing student", updated);

        Student student = manager.searchByRegistrationNumber("STU001");
        check("name was updated", student.getName().equals("Arjun K."));
        check("course was updated", student.getCourse().equals("B.Tech IT"));
        check("year was updated", student.getYear() == 3);
        check("marks were updated", student.getMarks() == 75.5);
        check("grade recalculated to C", student.calculateGrade().equals("C"));

        check("update of unknown student returns false",
                !manager.updateStudent("STU999", "Nobody", "B.Sc", 1, 50));

        boolean rejected = false;
        try {
            manager.updateStudent("STU001", "", "", 2, 150);
        } catch (IllegalArgumentException e) {
            rejected = true;
        }
        check("updating with invalid marks throws IllegalArgumentException", rejected);
        System.out.println();
    }

    private static void testDeleteStudent() {
        System.out.println("[TEST] Delete student record");
        StudentManager manager = newManager("build/test-delete.txt");
        manager.addStudent(sample("STU001", "Arjun Kumar", 88));
        manager.addStudent(sample("STU002", "Priya Sharma", 92));

        check("deleteStudent() returns true for an existing student",
                manager.deleteStudent("STU001"));
        check("student count is 1 after delete", manager.getStudentCount() == 1);
        check("deleted student can no longer be found",
                manager.searchByRegistrationNumber("STU001") == null);
        check("delete of unknown student returns false", !manager.deleteStudent("STU999"));
        System.out.println();
    }

    private static void testClassStatistics() {
        System.out.println("[TEST] Class average and top student");
        StudentManager manager = newManager("build/test-stats.txt");

        check("average of empty list is 0", manager.calculateClassAverage() == 0);
        check("top student of empty list is null", manager.getTopStudent() == null);

        manager.addStudent(sample("STU001", "Arjun Kumar", 80));
        manager.addStudent(sample("STU002", "Priya Sharma", 90));
        manager.addStudent(sample("STU003", "Rahul Verma", 70));

        check("class average is 80", Math.abs(manager.calculateClassAverage() - 80.0) < 0.0001);
        check("top student is Priya Sharma",
                manager.getTopStudent() != null && manager.getTopStudent().getName().equals("Priya Sharma"));
        System.out.println();
    }

    private static void testInheritanceAndPolymorphism() {
        System.out.println("[TEST] Inheritance and polymorphism");
        Student student = sample("STU001", "Arjun Kumar", 88);

        check("Student is a Person (inheritance)", student instanceof Person);
        check("inherited getter getName() works", student.getName().equals("Arjun Kumar"));

        Person person = student; // polymorphic reference
        check("getRole() is overridden -> Student", person.getRole().equals("Student"));
        check("toString() contains the registration number",
                student.toString().contains("STU001"));

        student.setPhoneNumber("9876543210");
        check("inherited setter setPhoneNumber() works",
                student.getPhoneNumber().equals("9876543210"));
        System.out.println();
    }

    private static void testFileStringRoundTrip() {
        System.out.println("[TEST] Saving/loading a student as text");
        Student original = sample("STU007", "Meera Iyer", 91.5);
        String line = original.toFileString();
        Student restored = Student.fromFileString(line);

        check("toFileString() has 8 fields separated by |", line.split("\\|", -1).length == 8);
        check("restored student is not null", restored != null);
        check("restored registration number matches", restored.getRegistrationNumber().equals("STU007"));
        check("restored name matches", restored.getName().equals("Meera Iyer"));
        check("restored marks match", restored.getMarks() == 91.5);
        check("malformed line returns null", Student.fromFileString("bad|line") == null);
        System.out.println();
    }

    private static void testFilePersistence() {
        System.out.println("[TEST] File persistence (save, restart, reload)");
        String fileName = "build/test-persistence.txt";

        StudentManager firstRun = newManager(fileName);
        firstRun.addStudent(sample("STU001", "Arjun Kumar", 88));
        firstRun.addStudent(sample("STU002", "Priya Sharma", 92));
        firstRun.saveStudentsToFile();

        File file = new File(fileName);
        check("data file was created", file.exists());
        check("data file is not empty", file.length() > 0);

        // Simulate restarting the application with a brand-new manager
        StudentManager secondRun = openManager(fileName);
        secondRun.loadStudentsFromFile();

        check("2 records were reloaded after restart", secondRun.getStudentCount() == 2);
        Student reloaded = secondRun.searchByRegistrationNumber("STU002");
        check("reloaded student is Priya Sharma",
                reloaded != null && reloaded.getName().equals("Priya Sharma"));
        check("reloaded marks are correct", reloaded != null && reloaded.getMarks() == 92);

        // A deletion must also persist
        secondRun.deleteStudent("STU001");
        secondRun.saveStudentsToFile();

        StudentManager thirdRun = openManager(fileName);
        thirdRun.loadStudentsFromFile();
        check("deletion persisted after restart", thirdRun.getStudentCount() == 1);
        check("remaining student is STU002",
                thirdRun.searchByRegistrationNumber("STU002") != null);
        System.out.println();
    }

    private static void testInvalidRecordsAreSkipped() {
        System.out.println("[TEST] Corrupted file lines are skipped safely");
        String fileName = "build/test-invalid.txt";

        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("STU001|Arjun Kumar|01-01-2005|arjun@mail.com|9876543210|B.Tech CSE|2|88.0\n");
            writer.write("this line is broken\n");
            writer.write("STU002|Priya|02-02-2005|priya@mail.com|9876543211|B.Tech CSE|two|92.0\n");
            writer.write("\n");
            writer.write("STU003|Rahul Verma|03-03-2005|rahul@mail.com|9876543212|B.Tech CSE|2|55.0\n");
        } catch (IOException e) {
            System.out.println("  could not write the test file: " + e.getMessage());
        }

        StudentManager manager = openManager(fileName);
        manager.loadStudentsFromFile();
        check("only the 2 valid records were loaded", manager.getStudentCount() == 2);
        check("valid record STU001 is present", manager.searchByRegistrationNumber("STU001") != null);
        System.out.println();
    }

    // ----- Helper methods -----

    private static void check(String description, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("  PASS: " + description);
        } else {
            failed++;
            System.out.println("  FAIL: " + description);
        }
    }

    private static Student sample(double marks) {
        return sample("STU999", "Test Student", marks);
    }

    private static Student sample(String regNo, String name, double marks) {
        return new Student(regNo, name, "01-01-2005", "student@college.edu",
                "9876543210", "B.Tech CSE", 2, marks);
    }

    private static String gradeOf(double marks) {
        return sample(marks).calculateGrade();
    }

    /** Creates a manager with an empty data file (used by the CRUD tests). */
    private static StudentManager newManager(String fileName) {
        File file = new File(fileName);
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }
        if (file.exists()) {
            file.delete(); // start every test with a clean file
        }
        return new StudentManager(fileName);
    }

    /**
     * Creates a manager that keeps the existing data file -
     * this is how the program behaves when it is restarted.
     */
    private static StudentManager openManager(String fileName) {
        File file = new File(fileName);
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }
        return new StudentManager(fileName);
    }
}
