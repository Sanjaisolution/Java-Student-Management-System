/*
 * Person.java
 *
 * A simple base class that represents a person.
 * It is used to demonstrate INHERITANCE: the Student class extends Person
 * and reuses all the fields and methods defined here.
 *
 * It also demonstrates ENCAPSULATION: all fields are private and can only
 * be accessed through public getter and setter methods.
 */
public class Person {

    // ----- Encapsulated fields (private = hidden from outside the class) -----
    private String name;
    private String dateOfBirth;
    private String email;
    private String phoneNumber;

    // ----- Constructor: used to initialise the object when it is created -----
    public Person(String name, String dateOfBirth, String email, String phoneNumber) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    // ----- Getters and Setters (Encapsulation) -----

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    // ----- Methods -----

    /**
     * Returns the role of this person.
     * The Student class overrides this method (POLYMORPHISM).
     */
    public String getRole() {
        return "Person";
    }

    /**
     * Displays the basic information of the person.
     * The Student class overrides this method (POLYMORPHISM).
     */
    public void displayInfo() {
        System.out.println("Name         : " + name);
        System.out.println("Date of Birth: " + dateOfBirth);
        System.out.println("Email        : " + email);
        System.out.println("Phone Number : " + phoneNumber);
    }
}
