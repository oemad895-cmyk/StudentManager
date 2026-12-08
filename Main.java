import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // 1. Read the number of students
        int size = readPositiveNumber();
        Student[] students = new Student[size];

        // 2. Read every student
        for (int i = 0; i < students.length; i++) {
            System.out.println("\n--- Student " + (i + 1) + " ---");

            // Read a unique ID first
            int id = readInt("Enter ID: ");
            while (isIdUsed(students, i, id)) {
                System.out.println("This ID is already used. Try another one.");
                id = readInt("Enter ID: ");
            }

            System.out.print("Enter name: ");
            String name = scanner.nextLine();

            double math = readGrade("Enter math grade (0-100): ");
            double science = readGrade("Enter science grade (0-100): ");

            students[i] = new Student(id, name, math, science);
        }

        // 3. Menu
        int choice;
        do {
            showMenu();
            choice = readInt("Choose an option: ");

            if (choice == 1) {
                displayAll(students);
            } else if (choice == 2) {
                searchById(students);
            } else if (choice == 3) {
                updateGrades(students);
            } else if (choice == 4) {
                showHighestAverage(students);
            } else if (choice == 5) {
                displayPassed(students);
            } else if (choice == 6) {
                showPassFailTotals(students);
            } else if (choice == 0) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid option. Try again.");
            }
        } while (choice != 0);
    }

    // ---------- Input helper methods ----------

    // Reads a whole number; asks again if the user types something that is not a number
    public static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String text = scanner.nextLine();
            try {
                return Integer.parseInt(text.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    // Reads a double; asks again if the user types something that is not a number
    public static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            String text = scanner.nextLine();
            try {
                return Double.parseDouble(text.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    // Keeps asking until the number of students is positive
    public static int readPositiveNumber() {
        int number = readInt("Enter number of students: ");
        while (number <= 0) {
            System.out.println("The number must be positive.");
            number = readInt("Enter number of students: ");
        }
        return number;
    }

    // Keeps asking until the grade is from 0 to 100
    public static double readGrade(String message) {
        double grade = readDouble(message);
        while (grade < 0 || grade > 100) {
            System.out.println("Grade must be from 0 to 100.");
            grade = readDouble(message);
        }
        return grade;
    }

    // ---------- Array helper methods ----------

    // Checks the first "filled" students in the array to see if the ID exists
    public static boolean isIdUsed(Student[] students, int filled, int id) {
        for (int i = 0; i < filled; i++) {
            if (students[i].getId() == id) {
                return true;
            }
        }
        return false;
    }

    // Returns the student with this ID, or null if not found
    public static Student findStudentById(Student[] students, int id) {
        for (int i = 0; i < students.length; i++) {
            if (students[i].getId() == id) {
                return students[i];
            }
        }
        return null;
    }

    // ---------- Menu methods ----------

    public static void showMenu() {
        System.out.println("\n===== MENU =====");
        System.out.println("1 - Display all students");
        System.out.println("2 - Search by ID");
        System.out.println("3 - Update grades");
        System.out.println("4 - Highest average");
        System.out.println("5 - Display passed students");
        System.out.println("6 - Pass/fail totals");
        System.out.println("0 - Exit");
    }

    // Option 1
    public static void displayAll(Student[] students) {
        System.out.println("Registered students: " + Student.getStudentCount());
        for (int i = 0; i < students.length; i++) {
            students[i].displayInfo();
        }
    }

    // Option 2
    public static void searchById(Student[] students) {
        int id = readInt("Enter ID to search: ");
        Student found = findStudentById(students, id);

        if (found == null) {
            System.out.println("Student not found.");
        } else {
            found.displayInfo();
        }
    }

    // Option 3
    public static void updateGrades(Student[] students) {
        int id = readInt("Enter ID of the student to update: ");
        Student found = findStudentById(students, id);

        if (found == null) {
            System.out.println("Student not found.");
        } else {
            double math = readGrade("Enter new math grade (0-100): ");
            double science = readGrade("Enter new science grade (0-100): ");
            found.setMathGrade(math);
            found.setScienceGrade(science);
            System.out.println("Grades updated.");
        }
    }

    // Option 4
    public static void showHighestAverage(Student[] students) {
        Student best = students[0];
        for (int i = 1; i < students.length; i++) {
            if (students[i].getAverage() > best.getAverage()) {
                best = students[i];
            }
        }
        System.out.println("Student with the highest average:");
        best.displayInfo();
    }

    // Option 5
    public static void displayPassed(Student[] students) {
        boolean anyPassed = false;
        for (int i = 0; i < students.length; i++) {
            if (students[i].getAverage() >= 60) {
                students[i].displayInfo();
                anyPassed = true;
            }
        }
        if (!anyPassed) {
            System.out.println("No students passed");
        }
    }

    // Option 6
    public static void showPassFailTotals(Student[] students) {
        int passed = 0;
        int failed = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i].getStatus().equals("Pass")) {
                passed = passed + 1;
            } else {
                failed = failed + 1;
            }
        }
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
