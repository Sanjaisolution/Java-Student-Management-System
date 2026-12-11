# Student Management System – Java

![Java](https://img.shields.io/badge/Java-17%2B-orange)
![Tests](https://img.shields.io/badge/tests-59%20passing-brightgreen)
![No dependencies](https://img.shields.io/badge/dependencies-none-brightgreen)
![Console application](https://img.shields.io/badge/interface-console-blue)

A beginner-friendly, console-based **Student Management System** written in **core Java**.
It lets a college administrator add, view, search, update and delete student records, calculate
marks and grades, and keep all data safely stored in a text file so nothing is lost when the
program is closed and started again.

The whole project is deliberately small and heavily commented: **4 source files, no external
libraries, no build tool required** – just the JDK.

---

## Table of Contents

1. [Project Introduction](#project-introduction)
2. [Features](#features)
3. [Technologies Used](#technologies-used)
4. [Java Concepts Demonstrated](#java-concepts-demonstrated)
5. [Project Structure](#project-structure)
6. [How to Compile and Run](#how-to-compile-and-run)
7. [How to Use the Application](#how-to-use-the-application)
8. [How Data Is Stored](#how-data-is-stored)
9. [Grading Rules](#grading-rules)
10. [Testing](#testing)
11. [Sample Output](#sample-output)
12. [Troubleshooting](#troubleshooting)

---

## Project Introduction

Educational institutions keep a record of every student: their registration number, name,
course, year of study and marks. Doing this on paper is slow and error-prone.

This project is a small, complete implementation of that idea as a **console application**:

* The user is shown a numbered menu in a loop.
* Each choice calls a method that performs one operation (add / view / search / update /
  delete / grades).
* Student objects live in an `ArrayList` while the program is running.
* After every change the list is written to `data/students.txt`, and it is read back on
  start-up, so **the data survives a restart**.

The code is written for learning: every class has a header comment explaining what it does and
which Java concepts it demonstrates.

---

## Features

| # | Feature | Description |
|---|---------|-------------|
| 1 | **Add a new student** | Enter registration number, name, date of birth, email, phone, course, year and marks. Duplicate registration numbers are rejected. |
| 2 | **View all students** | Displays every record in a neatly aligned table with the total count. |
| 3 | **Search by registration number** | Case-insensitive lookup that prints the full record of the matching student. |
| 4 | **Update student details** | Change name, course, year and/or marks. Pressing Enter keeps the current value, so you only edit what you need. |
| 5 | **Delete a student record** | Asks for confirmation before removing a record. |
| 6 | **Calculate marks and grades** | Shows each student's grade (A–F) and Pass/Fail status, the class average and the top student. |
| 7 | **File handling / persistence** | All records are saved to `data/students.txt` after every change and reloaded automatically on start-up. |
| 8 | **Safe input handling** | Wrong input (letters instead of numbers, marks over 100) never crashes the program – it asks again with a clear message. |

---

## Technologies Used

* **Language:** Java (JDK 17 or newer; the code uses no preview features)
* **Interface:** Command line / console (no GUI, no external libraries)
* **Data storage:** Plain text file (`data/students.txt`) using `BufferedReader` / `BufferedWriter`
* **Collections:** `java.util.ArrayList`
* **Build:** Plain `javac` / `java` commands (no Maven or Gradle needed)
* **Testing:** A self-contained plain-Java test suite in `tests/` (59 automated checks, no JUnit needed)
* **Optional continuous integration:** a ready-to-use GitHub Actions workflow is included in `ci/`

---

## Java Concepts Demonstrated

| Java concept | Where it is used |
|---|---|
| **Variables and data types** | `String`, `int`, `double`, `boolean` fields in `Student` and `Person` |
| **Conditional statements** | `if / else if / else` in `calculateGrade()`, `isPass()`, delete confirmation, menu validation |
| **Loops** | `while` menu loop in `Main`; `for-each` loops when listing, searching and averaging |
| **`switch` statement** | Menu choice handling in `Main.main()` |
| **Arrays / ArrayLists** | `ArrayList<Student>` in `StudentManager` holds every record |
| **Classes and objects** | `Person`, `Student`, `StudentManager`, `Main` |
| **Constructors** | `Person(...)`, `Student(...)`, `StudentManager(String fileName)` |
| **Methods** | Getters/setters, `calculateGrade()`, `addStudent()`, search/update/delete, save/load |
| **Encapsulation** | All fields `private`; access only through public getters/setters; validated `setMarks()` |
| **Inheritance** | `class Student extends Person` reuses name, date of birth, email and phone |
| **Polymorphism** | `@Override` of `getRole()` and `displayInfo()`; a `Student` is used through a `Person` reference |
| **Method overloading / overriding** | Overloaded `displayInfo()` implementations; `toString()` override |
| **Exception handling** | `try / catch / finally`, `InputMismatchException`, `NumberFormatException`, `IllegalArgumentException`, `IOException`, `FileNotFoundException` |
| **try-with-resources** | Readers and writers are closed automatically in `StudentManager` |
| **File I/O** | `FileReader`, `FileWriter`, `BufferedReader`, `BufferedWriter`, `File` |
| **String handling** | `split()`, `trim()`, `equalsIgnoreCase()`, `String.format` / `printf` |
| **Static members** | `Student.fromFileString()` and the shared `Main` fields |

---

## Project Structure

```
Java-Student-Management-System/
│
├── src/
│   ├── Main.java             # Entry point: menu loop and user input/output
│   ├── Person.java           # Base class (inheritance + encapsulation)
│   ├── Student.java          # Student record: extends Person, grades, file conversion
│   └── StudentManager.java   # ArrayList of students + CRUD + save/load from file
│
├── tests/
│   └── StudentManagementSystemTest.java   # 59 automated checks, no JUnit needed
│
├── samples/
│   ├── sample-session-1.txt  # Scripted input for a full demo run
│   └── sample-session-2.txt  # Scripted input for the "restart" demo run
│
├── ci/
│   └── github-actions-ci.yml # Optional CI workflow (copy to .github/workflows/ci.yml)
│
├── data/
│   ├── .gitkeep              # Keeps the folder in Git
│   └── students.txt          # Created automatically at runtime (not committed)
│
├── run.sh / run.bat          # One-command compile & run (Linux-macOS / Windows)
├── test.sh / test.bat        # One-command compile & run the test suite
├── .gitignore
└── README.md
```

---

## How to Compile and Run

### Prerequisites

* **JDK 17 or newer** installed (`java -version` should print a version).
  Download from <https://adoptium.net> or install via your package manager.
* Any terminal (Command Prompt / PowerShell on Windows, Terminal on Linux or macOS).

### Step 1 – Get the code

```bash
git clone https://github.com/Sanjaisolution/Java-Student-Management-System.git
cd Java-Student-Management-System
```

### Step 2 – Compile

From the project root:

```bash
javac -d out src/*.java
```

On **Windows** use:

```bat
javac -d out src\*.java
```

This creates the compiled `.class` files inside the `out` folder.

### Step 3 – Run

```bash
java -cp out Main
```

On **Windows**:

```bat
java -cp out Main
```

### Shortcut (optional)

```bash
./run.sh          # Linux / macOS
run.bat           # Windows (double-click also works)
```

> **Note:** always run the program from the project root folder, because the data file path
> `data/students.txt` is relative to the folder you start in.
> The `data` folder is created automatically on first save.

---

## How to Use the Application

When the program starts you see:

```
---------- MAIN MENU ----------
1. Add New Student
2. View All Students
3. Search Student by Registration Number
4. Update Student Details
5. Delete Student Record
6. View Marks and Grades
7. Save and Exit
-------------------------------
Enter your choice:
```

Type the number of the operation and press **Enter**:

* **1 – Add New Student:** answer the prompts one by one. Marks must be between 0 and 100,
  and the registration number must be unique.
* **2 – View All Students:** prints a table of every record.
* **3 – Search:** type a registration number, e.g. `STU002`. Upper/lower case does not matter.
* **4 – Update:** type the registration number, then press Enter on any field you want to keep
  unchanged and type a new value only where needed.
* **5 – Delete:** type the registration number and confirm with `y`.
* **6 – View Marks and Grades:** prints grades, Pass/Fail, the class average and the top student.
* **7 – Save and Exit:** writes everything to disk and closes the program.

---

## How Data Is Stored

Records are saved in `data/students.txt`, one student per line, with fields separated by `|`:

```
STU001|Arjun Kumar|15-08-2005|arjun.kumar@college.edu|9876543210|B.Tech CSE|2|88.0
STU003|Rahul Verma|09-11-2004|rahul.verma@college.edu|9988776655|B.Tech CSE|2|55.0
```

The order of the fields is:

`registrationNumber | name | dateOfBirth | email | phoneNumber | course | year | marks`

* The file is rewritten after every add / update / delete, so it always matches the screen.
* On start-up the file is read line by line and each line is turned back into a `Student`
  object (see `Student.fromFileString()`).
* **Corrupted or incomplete lines are skipped with a warning instead of crashing the app.**
* If the file does not exist yet (first run) the program simply starts with an empty list.
* `data/students.txt` is listed in `.gitignore` so personal records are not published to GitHub.

---

## Grading Rules

| Marks | Grade | Result |
|---|---|---|
| 90 – 100 | **A** | Pass |
| 80 – 89.99 | **B** | Pass |
| 70 – 79.99 | **C** | Pass |
| 60 – 69.99 | **D** | Pass |
| 0 – 59.99 | **F** | Fail |

---

## Testing

### Automated test suite

The project ships with a plain-Java test program (no JUnit, no downloads) that checks
**all CRUD operations, grade boundaries, exception handling and file persistence**:

```bash
javac -d out src/*.java
javac -cp out -d out-test tests/*.java
java -cp "out:out-test" StudentManagementSystemTest      # Linux / macOS
java -cp "out;out-test" StudentManagementSystemTest      # Windows
```

It prints `PASS` or `FAIL` for every check, and exits with an error code if anything fails.

### One-command shortcuts

```bash
./test.sh        # Linux / macOS
test.bat         # Windows
```

### What the test suite verifies

| Area | Checks |
|---|---|
| Grade calculation | A/B/C/D/F boundaries (100, 90, 89.99, 80, 70, 60, 59.99, 0) and Pass/Fail |
| Exception handling | Marks below 0 or above 100 throw `IllegalArgumentException` |
| Add | New student is stored; count increases |
| Duplicate protection | The same registration number cannot be added twice |
| View all | All records are returned in insertion order |
| Search | Found / not found / case-insensitive |
| Update | Name, course, year and marks change; grade recalculates; unknown ID returns `false` |
| Delete | Record removed; deleted record can no longer be found; unknown ID returns `false` |
| Statistics | Class average and top student, including the empty-list case |
| Inheritance & polymorphism | `Student` is a `Person`; `getRole()` returns `"Student"` |
| File format | `toFileString()` / `fromFileString()` round-trip, malformed lines rejected |
| **Persistence** | Save → new manager → reload gives the same records; a deletion also persists |
| **Corrupted data** | Broken lines in the data file are skipped, valid lines still load |

Current result of a real run:

```
   RESULT: 59 passed, 0 failed
```

### Optional: enable GitHub Actions

A ready-to-use workflow is stored in `ci/github-actions-ci.yml`. Copy it to
`.github/workflows/ci.yml`, commit and push, and GitHub will compile the project, run the
test suite and execute the application (with the scripted sessions in `samples/`) on every push,
on both JDK 17 and JDK 21.

### Manual test checklist

| Test | Steps | Expected result |
|---|---|---|
| Add | Menu `1`, enter `STU010`, name, etc. | "Student added successfully!" |
| Duplicate | Add `STU010` again | "already exists!" and no second record |
| View | Menu `2` | Table shows all records and the total |
| Search | Menu `3`, enter `STU010` | Full student details are displayed |
| Search missing | Menu `3`, enter `STU999` | "No student found…" |
| Update | Menu `4`, change marks to `95` | Details updated, grade becomes A |
| Invalid marks | Add a student with marks `150` | "Marks must be between 0 and 100" and the prompt repeats |
| Invalid number | Type `abc` at a number prompt | "Invalid input! Please enter a number." |
| Delete | Menu `5`, confirm `y` | "Student record deleted successfully!" |
| Grades | Menu `6` | Grade, status, class average and top student |
| Persistence | Menu `7`, then run the program again | "Loaded N student record(s)" with the same data |

---

## Sample Output

The transcript below is taken from an **actual run** of the program.

### Start-up and adding students

```
==================================================
        STUDENT MANAGEMENT SYSTEM (Java)
==================================================
No previous data file found. Starting with an empty list.
Loaded 0 student record(s).

---------- MAIN MENU ----------
1. Add New Student
2. View All Students
3. Search Student by Registration Number
4. Update Student Details
5. Delete Student Record
6. View Marks and Grades
7. Save and Exit
-------------------------------
Enter your choice: 1

--- Add New Student ---
Enter Registration Number (e.g. STU001): STU001
Enter Full Name: Arjun Kumar
Enter Date of Birth (DD-MM-YYYY): 15-08-2005
Enter Email: arjun.kumar@college.edu
Enter Phone Number: 9876543210
Enter Course (e.g. B.Tech CSE): B.Tech CSE
Enter Year of Study: 2
Enter Marks (0-100): 88
Student added successfully!
```

### Viewing all students (menu option 2)

```
--- All Students ---
Reg. No    Name                   Course           Year   Marks
--------------------------------------------------------------------------------
STU001     Arjun Kumar            B.Tech CSE       2      88.0
STU002     Priya Sharma           B.Tech CSE       2      92.5
STU003     Rahul Verma            B.Tech CSE       2      55.0
Total students: 3
```

### Searching by registration number (menu option 3)

```
--- Search Student ---
Enter Registration Number: STU002

Student found! Role: Student
Name         : Priya Sharma
Date of Birth: 22-03-2005
Email        : priya.sharma@college.edu
Phone Number : 9123456780
Reg. Number  : STU002
Course       : B.Tech CSE
Year         : 2
Marks        : 92.5
Grade        : A
Status       : Pass
```

### Updating a record (menu option 4) – only the fields you type are changed

```
--- Update Student Details ---
Enter Registration Number to update: STU001
Current details:
Name         : Arjun Kumar
...
Marks        : 88.0
Grade        : B
Status       : Pass

Enter new values (just press Enter to keep the current value):
New Name [Arjun Kumar]: Arjun Kumar R
New Course [B.Tech CSE]:
New Year [2]: 3
New Marks [88.0]: 75.5
Student details updated successfully!
```

### Deleting a record (menu option 5) – asks for confirmation

```
--- Delete Student Record ---
Enter Registration Number to delete: STU002
You are about to delete:
Name         : Priya Sharma
...
Marks        : 92.5
Grade        : A
Status       : Pass
Are you sure you want to delete this record? (y/n): y
Student record deleted successfully!
```

### Marks, grades, class average and top student (menu option 6)

```
--- Marks and Grades ---
Reg. No    Name                   Marks    Grade  Status
--------------------------------------------------------------------------------
STU001     Arjun Kumar R          75.5     C      Pass
STU003     Rahul Verma            55.0     F      Fail
--------------------------------------------------------------------------------
Class Average : 65.25
Top Student   : Arjun Kumar R (STU001) with 75.5 marks
```

### Invalid input is handled, never crashes

```
Enter your choice: 8
Invalid choice! Please enter a number between 1 and 7.

Enter your choice: abc
Invalid input! Please enter a whole number.

Enter Marks (0-100): 150
Marks must be between 0 and 100. Please try again.
```

### Restarting the program – the data is still there

```
$ java -cp out Main

==================================================
        STUDENT MANAGEMENT SYSTEM (Java)
==================================================
Loaded 2 student record(s).
```

The saved file `data/students.txt` after that session:

```
STU001|Arjun Kumar R|15-08-2005|arjun.kumar@college.edu|9876543210|B.Tech CSE|3|75.5
STU003|Rahul Verma|09-11-2004|rahul.verma@college.edu|9988776655|B.Tech CSE|2|55.0
```

---

## Troubleshooting

| Problem | Solution |
|---|---|
| `javac: command not found` / `'javac' is not recognized` | The JDK is not installed, or its `bin` folder is not on the `PATH`. Install a JDK (17+) and open a new terminal. |
| `Error: Could not find or load main class Main` | Run the program from the project root and compile first with `javac -d out src/*.java`. |
| `no suitable method found` / class version error | The project needs JDK 17+. Check with `java -version`. |
| Records disappear after restart | Make sure you exit with option **7** (or that the data file exists in `data/students.txt`) and that you start the program from the project root. |
| `Warning: skipping invalid record` | A line in `data/students.txt` is incomplete or has non-numeric year/marks. Delete that line or fix it. |

---

## Author

**Sanjaisolution** – college skill-development assignment (Java).

If you found this project useful, feel free to star the repository.
