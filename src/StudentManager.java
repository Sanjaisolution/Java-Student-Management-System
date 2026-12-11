/*
 * StudentManager.java
 *
 * Manages the collection of Student objects.
 * It demonstrates:
 *   - ArrayList            : storing many Student objects in one list
 *   - File handling        : saving records to a file and loading them back
 *   - Exception handling   : IOException, FileNotFoundException
 *   - try-with-resources   : files are closed automatically
 *   - Loops & conditionals : searching, updating and deleting records
 */
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class StudentManager {

    // The list that holds all student records in memory
    private ArrayList<Student> students;

    // Name of the file used to save/load records, e.g. "data/students.txt"
    private String fileName;

    /** Constructor: creates an empty list and remembers the data file name. */
    public StudentManager(String fileName) {
        this.students = new ArrayList<>();
        this.fileName = fileName;
    }

    // ----- CRUD operations -----

    /**
     * Adds a new student.
     * Returns false (and adds nothing) if the registration number already exists.
     */
    public boolean addStudent(Student student) {
        if (searchByRegistrationNumber(student.getRegistrationNumber()) != null) {
            return false; // duplicate registration number
        }
        students.add(student);
        return true;
    }

    /** Returns the list of all students. */
    public ArrayList<Student> getAllStudents() {
        return students;
    }

    /**
     * Searches for a student by registration number.
     * Returns the Student object, or null if not found.
     */
    public Student searchByRegistrationNumber(String registrationNumber) {
        for (Student student : students) { // for-each loop
            if (student.getRegistrationNumber().equalsIgnoreCase(registrationNumber)) {
                return student;
            }
        }
        return null; // not found
    }

    /**
     * Updates the details of an existing student.
     * Empty strings / unchanged values keep the old data.
     * Returns false if no student has the given registration number.
     */
    public boolean updateStudent(String registrationNumber, String newName,
                                 String newCourse, int newYear, double newMarks) {
        Student student = searchByRegistrationNumber(registrationNumber);
        if (student == null) {
            return false; // nothing to update
        }
        if (!newName.isEmpty()) {
            student.setName(newName);
        }
        if (!newCourse.isEmpty()) {
            student.setCourse(newCourse);
        }
        student.setYear(newYear);
        student.setMarks(newMarks); // validated setter may throw IllegalArgumentException
        return true;
    }

    /**
     * Deletes the student with the given registration number.
     * Returns false if no such student exists.
     */
    public boolean deleteStudent(String registrationNumber) {
        Student student = searchByRegistrationNumber(registrationNumber);
        if (student == null) {
            return false; // nothing to delete
        }
        students.remove(student);
        return true;
    }

    /** Returns how many students are currently stored. */
    public int getStudentCount() {
        return students.size();
    }

    // ----- Extra statistics -----

    /** Calculates the average marks of the whole class (0 if empty). */
    public double calculateClassAverage() {
        if (students.isEmpty()) {
            return 0;
        }
        double total = 0;
        for (Student student : students) {
            total += student.getMarks();
        }
        return total / students.size();
    }

    /** Returns the student with the highest marks, or null if the list is empty. */
    public Student getTopStudent() {
        Student top = null;
        for (Student student : students) {
            if (top == null || student.getMarks() > top.getMarks()) {
                top = student;
            }
        }
        return top;
    }

    // ----- File handling: save & load -----

    /**
     * Saves all student records to the data file, one student per line.
     * The file is overwritten each time, so it always matches the current list.
     */
    public void saveStudentsToFile() {
        // Make sure the parent folder (e.g. "data") exists
        File file = new File(fileName);
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }

        // try-with-resources: the file is closed automatically
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (Student student : students) {
                writer.write(student.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error: could not save student records to " + fileName);
            System.out.println("Reason: " + e.getMessage());
        }
    }

    /**
     * Loads student records from the data file into the list.
     * If the file does not exist yet (first run), it simply starts empty.
     * Invalid lines are skipped with a warning instead of crashing the program.
     */
    public void loadStudentsFromFile() {
        students.clear(); // start fresh before loading

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue; // skip blank lines
                }
                try {
                    Student student = Student.fromFileString(line);
                    if (student != null) {
                        students.add(student);
                    } else {
                        System.out.println("Warning: skipping invalid record -> " + line);
                    }
                } catch (Exception e) {
                    System.out.println("Warning: skipping unreadable record -> " + line);
                }
            }
        } catch (FileNotFoundException e) {
            // First run of the program: no data file yet, that is fine.
            System.out.println("No previous data file found. Starting with an empty list.");
        } catch (IOException e) {
            System.out.println("Error: could not load student records from " + fileName);
            System.out.println("Reason: " + e.getMessage());
        }
    }
}
