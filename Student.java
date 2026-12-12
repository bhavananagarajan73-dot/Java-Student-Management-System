/**
 * Represents a single student with personal details and subject marks.
 */
public class Student {
    private int rollNumber;
    private String name;
    private double mathMarks;
    private double scienceMarks;
    private double englishMarks;

    /**
     * Constructor to initialize a Student object with all required details.
     */
    public Student(int rollNumber, String name, double mathMarks, double scienceMarks, double englishMarks) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.mathMarks = mathMarks;
        this.scienceMarks = scienceMarks;
        this.englishMarks = englishMarks;
    }

    /**
     * Returns the student's roll number.
     */
    public int getRollNumber() {
        return rollNumber;
    }

    /**
     * Updates the student's marks for Math, Science, and English.
     */
    public void updateMarks(double mathMarks, double scienceMarks, double englishMarks) {
        this.mathMarks = mathMarks;
        this.scienceMarks = scienceMarks;
        this.englishMarks = englishMarks;
    }

    /**
     * Calculates and returns the total marks across all three subjects.
     */
    public double calculateTotalMarks() {
        return mathMarks + scienceMarks + englishMarks;
    }

    /**
     * Calculates and returns the average marks across all three subjects.
     */
    public double calculateAverageMarks() {
        return calculateTotalMarks() / 3.0;
    }

    /**
     * Calculates and returns the overall percentage out of 300 total marks.
     */
    public double calculatePercentage() {
        return (calculateTotalMarks() / 300.0) * 100.0;
    }

    /**
     * Assigns a letter grade based on the student's percentage.
     */
    public String calculateGrade() {
        double percentage = calculatePercentage();
        if (percentage >= 90.0) {
            return "A+";
        } else if (percentage >= 80.0) {
            return "A";
        } else if (percentage >= 70.0) {
            return "B";
        } else if (percentage >= 60.0) {
            return "C";
        } else if (percentage >= 40.0) {
            return "D";
        } else {
            return "F";
        }
    }

    /**
     * Returns "Pass" if the percentage is at least 40.0, otherwise "Fail".
     */
    public String getResultStatus() {
        return calculatePercentage() >= 40.0 ? "Pass" : "Fail";
    }

    /**
     * Prints a performance report with totals, average, percentage, grade, and Pass/Fail status.
     */
    public void displayPerformanceReport() {
        System.out.println("----------------------------------------");
        System.out.println("Name        : " + name);
        System.out.println("Roll Number : " + rollNumber);
        System.out.printf("Total Marks : %.2f / 300.00%n", calculateTotalMarks());
        System.out.printf("Average     : %.2f%n", calculateAverageMarks());
        System.out.printf("Percentage  : %.2f%%%n", calculatePercentage());
        System.out.println("Grade       : " + calculateGrade());
        System.out.println("Status      : " + getResultStatus());
        System.out.println("----------------------------------------");
    }

    /**
     * Converts the student record into a single text line for saving to students.txt.
     */
    public String toFileString() {
        String safeName = name.replace("|", " ");
        return rollNumber + "|" + safeName + "|" + mathMarks + "|" + scienceMarks + "|" + englishMarks;
    }

    /**
     * Creates a Student object from a saved line in students.txt.
     * Throws IllegalArgumentException if the line format or numbers are invalid.
     */
    public static Student fromFileString(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length != 5) {
            throw new IllegalArgumentException("Expected 5 fields separated by '|'.");
        }

        int rollNumber = Integer.parseInt(parts[0].trim());
        String name = parts[1].trim();
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }

        double mathMarks = Double.parseDouble(parts[2].trim());
        double scienceMarks = Double.parseDouble(parts[3].trim());
        double englishMarks = Double.parseDouble(parts[4].trim());

        if (mathMarks < 0 || mathMarks > 100
                || scienceMarks < 0 || scienceMarks > 100
                || englishMarks < 0 || englishMarks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }

        return new Student(rollNumber, name, mathMarks, scienceMarks, englishMarks);
    }

    /**
     * Prints the student's details, individual marks, total, and average.
     */
    public void displayDetails() {
        System.out.println("----------------------------------------");
        System.out.println("Roll Number   : " + rollNumber);
        System.out.println("Name          : " + name);
        System.out.printf("Math Marks    : %.2f%n", mathMarks);
        System.out.printf("Science Marks : %.2f%n", scienceMarks);
        System.out.printf("English Marks : %.2f%n", englishMarks);
        System.out.printf("Total Marks   : %.2f / 300.00%n", calculateTotalMarks());
        System.out.printf("Average Marks : %.2f%n", calculateAverageMarks());
        System.out.println("----------------------------------------");
    }
}
