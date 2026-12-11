/*
 * Student.java
 *
 * Represents a single student.
 * It EXTENDS the Person class (INHERITANCE), so it automatically gets
 * name, dateOfBirth, email and phoneNumber from Person.
 *
 * Concepts demonstrated:
 *   - Inheritance        : Student extends Person
 *   - Polymorphism       : getRole() and displayInfo() are overridden
 *   - Encapsulation      : private fields + getters/setters
 *   - Constructors       : a parameterised constructor that calls super()
 *   - Exception handling : setMarks() throws IllegalArgumentException
 */
public class Student extends Person {

    // ----- Student-specific fields -----
    private String registrationNumber; // unique ID, e.g. "STU001"
    private String course;             // e.g. "B.Tech CSE"
    private int year;                  // year of study, e.g. 1, 2, 3, 4
    private double marks;              // marks out of 100

    /**
     * Parameterised constructor.
     * super(...) calls the Person constructor to initialise the inherited fields.
     */
    public Student(String registrationNumber, String name, String dateOfBirth,
                   String email, String phoneNumber, String course, int year, double marks) {
        super(name, dateOfBirth, email, phoneNumber);
        this.registrationNumber = registrationNumber;
        this.course = course;
        this.year = year;

        // Validate the marks before storing them (EXCEPTION HANDLING).
        // The setter below uses the same rule, but validating here first means
        // an invalid Student object is never created at all.
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100, but got: " + marks);
        }
        this.marks = marks;
    }

    // ----- Getters and Setters (Encapsulation) -----

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getMarks() {
        return marks;
    }

    /**
     * Validated setter: marks must always be between 0 and 100.
     * If an invalid value is given, an IllegalArgumentException is thrown
     * (EXCEPTION HANDLING) instead of silently storing wrong data.
     */
    public void setMarks(double marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100, but got: " + marks);
        }
        this.marks = marks;
    }

    // ----- Business logic -----

    /**
     * Calculates the grade for the student's marks.
     *   A : 90 - 100
     *   B : 80 - 89.99
     *   C : 70 - 79.99
     *   D : 60 - 69.99
     *   F : below 60 (Fail)
     */
    public String calculateGrade() {
        if (marks >= 90) {
            return "A";
        } else if (marks >= 80) {
            return "B";
        } else if (marks >= 70) {
            return "C";
        } else if (marks >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    /** A student passes if the marks are 60 or above. */
    public boolean isPass() {
        return marks >= 60;
    }

    // ----- Polymorphism: overriding methods from Person -----

    @Override
    public String getRole() {
        return "Student";
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); // reuse Person's display logic
        System.out.println("Reg. Number  : " + registrationNumber);
        System.out.println("Course       : " + course);
        System.out.println("Year         : " + year);
        System.out.println("Marks        : " + marks);
        System.out.println("Grade        : " + calculateGrade());
        System.out.println("Status       : " + (isPass() ? "Pass" : "Fail"));
    }

    // ----- File handling helpers -----

    /**
     * Converts this student into a single line of text so it can be saved
     * to a file. Fields are separated by the '|' character:
     *   regNo|name|dateOfBirth|email|phone|course|year|marks
     */
    public String toFileString() {
        return registrationNumber + "|"
                + getName() + "|"
                + getDateOfBirth() + "|"
                + getEmail() + "|"
                + getPhoneNumber() + "|"
                + course + "|"
                + year + "|"
                + marks;
    }

    /**
     * Rebuilds a Student object from a line read from the data file.
     * Returns null if the line is not in the expected format.
     */
    public static Student fromFileString(String line) {
        // split with limit -1 so empty trailing fields are kept
        String[] parts = line.split("\\|", -1);
        if (parts.length != 8) {
            return null; // invalid record
        }
        try {
            String regNo = parts[0].trim();
            String name = parts[1].trim();
            String dob = parts[2].trim();
            String email = parts[3].trim();
            String phone = parts[4].trim();
            String course = parts[5].trim();
            int year = Integer.parseInt(parts[6].trim());
            double marks = Double.parseDouble(parts[7].trim());
            return new Student(regNo, name, dob, email, phone, course, year, marks);
        } catch (NumberFormatException e) {
            return null; // year/marks were not numbers -> invalid record
        }
    }

    // ----- toString() override: handy for printing a student in one line -----

    @Override
    public String toString() {
        return registrationNumber + " | " + getName() + " | " + course
                + " | Year " + year + " | Marks: " + marks + " | Grade: " + calculateGrade();
    }
}
