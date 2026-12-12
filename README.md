# Java Student Management System

A beginner-friendly, console-based Student Management System written in Java. It lets you add, view, search, update, and delete student records, generate performance reports with grades and Pass/Fail status, and automatically save data to a local text file (`students.txt`).

---

## Project Overview

This project is designed to demonstrate core Java and Object-Oriented Programming (OOP) fundamentals in a clean, practical application. Each student record is modeled as a `Student` object containing a roll number, name, and marks for three subjects (**Math**, **Science**, and **English**). The `Main` class provides an interactive terminal menu, validates user input, and keeps all records synchronized with `students.txt`.

---

## Features

- **Add Student:** Enter roll number, student name, and marks (`0–100`) for Math, Science, and English with input validation.
- **Display All Students:** View all saved student records along with individual subject marks, total marks (`/ 300.00`), and average marks.
- **Search Student:** Find a student quickly by roll number and display their details.
- **Update Student:** Update a student's Math, Science, and English marks by roll number and automatically recalculate total and average marks.
- **Delete Student:** Remove a student record by roll number and update `students.txt`.
- **Student Performance Report:** Display each student's name, roll number, total marks, average, percentage, letter grade (`A+`, `A`, `B`, `C`, `D`, or `F`), and `Pass`/`Fail` status.
- **Automatic File Persistence:** Loads saved records from `students.txt` at startup and saves changes automatically on every add, update, and delete operation.

### Grading Scale

| Percentage | Grade | Status |
| :--- | :--- | :--- |
| `90.00% – 100.00%` | `A+` | Pass |
| `80.00% – 89.99%` | `A` | Pass |
| `70.00% – 79.99%` | `B` | Pass |
| `60.00% – 69.99%` | `C` | Pass |
| `40.00% – 59.99%` | `D` | Pass |
| `Below 40.00%` | `F` | Fail |

---

## Technologies Used

- **Language:** Java (Java SE; verified on JDK 25)
- **Standard Libraries:**
  - `java.util.Scanner` for reading user input from the console
  - `java.util.ArrayList` for storing student objects in memory
  - `java.io.*` (`File`, `BufferedReader`, `FileReader`, `BufferedWriter`, `FileWriter`, `IOException`) for persistent file storage

---

## Project Folder Structure

```text
studentManagement/
├── Main.java        # Entry point, interactive menu, input validation, and file I/O
├── Student.java     # Student model, calculations, reports, and file serialization
├── students.txt     # Auto-generated text file storing saved student records
└── README.md        # Project documentation
```

---

## How to Install and Run

### Prerequisites

- **Java Development Kit (JDK)** installed on your machine (verify with `java -version` and `javac -version`).

### Steps

1. Open a terminal or command prompt inside the `studentManagement` folder:
   ```bash
   cd studentManagement
   ```
2. Compile the Java source files:
   ```bash
   javac Student.java Main.java
   ```
3. Run the application:
   ```bash
   java Main
   ```

> **Note:** On the first run, `students.txt` will be created automatically as soon as you add your first student.

---

## Sample Output

```text
=== Student Management System ===

Choose an option:
1. Add Student
2. Display All Students
3. Search Student
4. Update Student
5. Delete Student
6. Student Performance Report
7. Exit
Enter your choice (1-7): 1
Enter Roll Number: 101
Enter Student Name: Aarav Sharma
Enter Math Marks (0-100): 92
Enter Science Marks (0-100): 95
Enter English Marks (0-100): 91
Student added successfully!

Choose an option:
1. Add Student
2. Display All Students
3. Search Student
4. Update Student
5. Delete Student
6. Student Performance Report
7. Exit
Enter your choice (1-7): 6

=== Student Performance Report (1) ===
----------------------------------------
Name        : Aarav Sharma
Roll Number : 101
Total Marks : 278.00 / 300.00
Average     : 92.67
Percentage  : 92.67%
Grade       : A+
Status      : Pass
----------------------------------------
```

---

## Concepts Used

- **Classes & Objects:** `Student` serves as the blueprint for student records, and each entry added at runtime is an individual `Student` object stored in an `ArrayList<Student>`.
- **Constructors:** `Student(int rollNumber, String name, double mathMarks, double scienceMarks, double englishMarks)` initializes every new student object with valid starting values.
- **Encapsulation:** Student fields (`rollNumber`, `name`, `mathMarks`, `scienceMarks`, `englishMarks`) are marked `private` and accessed or updated safely through public methods like `getRollNumber()` and `updateMarks(...)`.
- **Methods:** Reusable instance methods (`calculateTotalMarks()`, `calculateAverageMarks()`, `calculatePercentage()`, `calculateGrade()`, `getResultStatus()`, `displayDetails()`, `displayPerformanceReport()`) keep logic modular and easy to read.
- **File Handling & Exception Safety:** Uses `BufferedReader` and `BufferedWriter` inside `try-with-resources` blocks to read and write pipe-delimited records (`rollNumber|name|math|science|english`) in `students.txt`, while catching `IOException` and skipping malformed lines safely.

---

## Future Improvements

- Prevent duplicate roll numbers when adding new students.
- Add subject-wise minimum pass criteria in addition to overall percentage.
- Allow editing a student's name or roll number in the Update Student menu.
- Support sorting student records by roll number, name, or percentage.
- Add class-wide summary statistics (topper, class average, and pass rate).
- Support filtering the Performance Report for a single student by roll number.
