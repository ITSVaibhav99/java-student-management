import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Console application for managing an in-memory list of students. */
public class StudentManagementSystem {
    private final List<Student> students = new ArrayList<Student>();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new StudentManagementSystem().run();
    }

    private void run() {
        System.out.println("\n========================================");
        System.out.println("       STUDENT MANAGEMENT SYSTEM");
        System.out.println("========================================");
        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Choose an option: ");
            try {
                switch (choice) {
                    case 1: addStudent(); break;
                    case 2: displayStudents(); break;
                    case 3: searchStudent(); break;
                    case 4: updateStudent(); break;
                    case 5: deleteStudent(); break;
                    case 0: running = false; System.out.println("Goodbye!"); break;
                    default: System.out.println("Please choose a number from 0 to 5.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Input error: " + ex.getMessage());
            }
        }
        scanner.close();
    }

    private void showMenu() {
        System.out.println("\n----------------------------------------");
        System.out.println("1. Add student       2. Display all");
        System.out.println("3. Search by ID      4. Update student");
        System.out.println("5. Delete student    0. Exit");
        System.out.println("----------------------------------------");
    }

    private void addStudent() {
        int id = readPositiveInt("Student ID: ");
        if (findById(id) != null) {
            System.out.println("A student with ID " + id + " already exists.");
            return;
        }
        String name = readRequiredText("Name: ");
        String course = readRequiredText("Course: ");
        double marks = readMarks("Marks (0-100): ");
        students.add(new Student(id, name, course, marks));
        System.out.println("Student added successfully.");
    }

    private void displayStudents() {
        if (students.isEmpty()) { System.out.println("No student records found."); return; }
        printHeader();
        for (Student student : students) System.out.println(student);
    }

    private void searchStudent() {
        Student student = findById(readPositiveInt("Enter student ID: "));
        if (student == null) System.out.println("Student not found.");
        else { printHeader(); System.out.println(student); }
    }

    private void updateStudent() {
        Student student = findById(readPositiveInt("Enter student ID to update: "));
        if (student == null) { System.out.println("Student not found."); return; }
        System.out.println("Enter the updated information.");
        student.setName(readRequiredText("Name: "));
        student.setCourse(readRequiredText("Course: "));
        student.setMarks(readMarks("Marks (0-100): "));
        System.out.println("Student updated successfully.");
    }

    private void deleteStudent() {
        Student student = findById(readPositiveInt("Enter student ID to delete: "));
        if (student == null) { System.out.println("Student not found."); return; }
        students.remove(student);
        System.out.println("Student deleted successfully.");
    }

    private Student findById(int id) {
        for (Student student : students) if (student.getId() == id) return student;
        return null;
    }

    private void printHeader() {
        System.out.printf("%-8s %-24s %-18s %6s%n", "ID", "NAME", "COURSE", "MARKS");
        System.out.println("----------------------------------------------------------");
    }

    private String readRequiredText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be blank. Please try again.");
        }
    }

    private int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value > 0) return value;
            System.out.println("Enter a positive whole number.");
        }
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(scanner.nextLine().trim()); }
            catch (NumberFormatException ex) { System.out.println("Enter a valid whole number."); }
        }
    }

    private double readMarks(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double marks = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(marks) && marks >= 0 && marks <= 100) return marks;
            } catch (NumberFormatException ex) {
                // Show the same clear validation message for text and out-of-range values.
            }
            System.out.println("Marks must be a number from 0 to 100.");
        }
    }
}
