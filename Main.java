import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Entry point for the beginner-friendly Student Management System.
 */
public class Main {
    private static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = loadStudentsFromFile();
        boolean running = true;

        System.out.println("=== Student Management System ===");
        if (!students.isEmpty()) {
            System.out.println("Loaded " + students.size() + " student(s) from " + FILE_NAME + ".");
        }

        while (running) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Student Performance Report");
            System.out.println("7. Exit");
            System.out.print("Enter your choice (1-7): ");

            int choice = readInt(scanner);

            switch (choice) {
                case 1:
                    Student newStudent = createStudentFromInput(scanner);
                    students.add(newStudent);
                    saveStudentsToFile(students);
                    System.out.println("Student added successfully!");
                    break;
                case 2:
                    displayAllStudents(students);
                    break;
                case 3:
                    searchStudentByRollNumber(scanner, students);
                    break;
                case 4:
                    updateStudentMarks(scanner, students);
                    break;
                case 5:
                    deleteStudentByRollNumber(scanner, students);
                    break;
                case 6:
                    displayPerformanceReports(students);
                    break;
                case 7:
                    running = false;
                    System.out.println("Exiting Student Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from 1 to 7.");
            }
        }

        scanner.close();
    }

    /**
     * Prompts the user for student details using Scanner and returns a new Student object.
     */
    private static Student createStudentFromInput(Scanner scanner) {
        System.out.print("Enter Roll Number: ");
        int rollNumber = readInt(scanner);

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();
        while (name.isEmpty()) {
            System.out.print("Name cannot be empty. Enter Student Name: ");
            name = scanner.nextLine().trim();
        }

        double mathMarks = readMarks(scanner, "Math");
        double scienceMarks = readMarks(scanner, "Science");
        double englishMarks = readMarks(scanner, "English");

        return new Student(rollNumber, name, mathMarks, scienceMarks, englishMarks);
    }

    /**
     * Displays details for every student stored in the list.
     */
    private static void displayAllStudents(ArrayList<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No students added yet.");
            return;
        }

        System.out.println("\n=== Student Records (" + students.size() + ") ===");
        for (Student student : students) {
            student.displayDetails();
        }
    }

    /**
     * Displays the performance report (total, average, percentage, grade, status) for all students.
     */
    private static void displayPerformanceReports(ArrayList<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No students added yet.");
            return;
        }

        System.out.println("\n=== Student Performance Report (" + students.size() + ") ===");
        for (Student student : students) {
            student.displayPerformanceReport();
        }
    }

    /**
     * Searches for a student by roll number and displays their details if found.
     */
    private static void searchStudentByRollNumber(Scanner scanner, ArrayList<Student> students) {
        System.out.print("Enter Roll Number to search: ");
        int searchRollNumber = readInt(scanner);

        Student student = findStudentByRollNumber(students, searchRollNumber);
        if (student != null) {
            System.out.println("\nStudent found:");
            student.displayDetails();
        } else {
            System.out.println("Student not found");
        }
    }

    /**
     * Updates a student's marks by roll number and displays the recalculated details.
     */
    private static void updateStudentMarks(Scanner scanner, ArrayList<Student> students) {
        System.out.print("Enter Roll Number to update: ");
        int rollNumber = readInt(scanner);

        Student student = findStudentByRollNumber(students, rollNumber);
        if (student == null) {
            System.out.println("Student not found");
            return;
        }

        double mathMarks = readMarks(scanner, "Math");
        double scienceMarks = readMarks(scanner, "Science");
        double englishMarks = readMarks(scanner, "English");

        student.updateMarks(mathMarks, scienceMarks, englishMarks);
        saveStudentsToFile(students);
        System.out.println("Student marks updated successfully!");
        student.displayDetails();
    }

    /**
     * Deletes a student record matching the entered roll number.
     */
    private static void deleteStudentByRollNumber(Scanner scanner, ArrayList<Student> students) {
        System.out.print("Enter Roll Number to delete: ");
        int rollNumber = readInt(scanner);

        Student student = findStudentByRollNumber(students, rollNumber);
        if (student == null) {
            System.out.println("Student not found");
            return;
        }

        students.remove(student);
        saveStudentsToFile(students);
        System.out.println("Student deleted successfully");
    }

    /**
     * Loads saved student records from students.txt when the program starts.
     */
    private static ArrayList<Student> loadStudentsFromFile() {
        ArrayList<Student> students = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return students;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) {
                    continue;
                }
                try {
                    students.add(Student.fromFileString(line));
                } catch (IllegalArgumentException e) {
                    System.out.println("Warning: Skipping invalid record on line " + lineNumber + " in " + FILE_NAME + ".");
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading student records from " + FILE_NAME + ": " + e.getMessage());
        }

        return students;
    }

    /**
     * Saves all student records to students.txt, keeping the file in sync with the list.
     */
    private static void saveStudentsToFile(ArrayList<Student> students) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student student : students) {
                writer.write(student.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving student records to " + FILE_NAME + ": " + e.getMessage());
        }
    }

    /**
     * Finds and returns the Student with the matching roll number, or null if not found.
     */
    private static Student findStudentByRollNumber(ArrayList<Student> students, int rollNumber) {
        for (Student student : students) {
            if (student.getRollNumber() == rollNumber) {
                return student;
            }
        }
        return null;
    }

    /**
     * Reads a valid integer from Scanner, retrying if the user types non-numeric text.
     */
    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid whole number: ");
            scanner.nextLine();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // Consume the leftover newline character
        return value;
    }

    /**
     * Reads valid marks (0 to 100) for a given subject.
     */
    private static double readMarks(Scanner scanner, String subjectName) {
        while (true) {
            System.out.print("Enter " + subjectName + " Marks (0-100): ");
            if (!scanner.hasNextDouble()) {
                System.out.println("Please enter a valid number.");
                scanner.nextLine();
                continue;
            }
            double marks = scanner.nextDouble();
            scanner.nextLine(); // Consume the leftover newline character
            if (marks >= 0 && marks <= 100) {
                return marks;
            }
            System.out.println("Marks must be between 0 and 100.");
        }
    }
}
