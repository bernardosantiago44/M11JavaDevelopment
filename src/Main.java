import java.util.*;
import java.util.stream.Collectors;

public class Main {
    private static final double PASSING_GRADE = 70;

    static HashMap<String, Double>  students = new HashMap<>();

    public static void main(String[] args) {
        Run();
    }

    private static void Run() {
        final String menu = """
                ╔══════════════════════════════════╗
                ║     STUDENT SYSTEM v1.0          ║
                ╠══════════════════════════════════╣
                ║  1. Register students            ║
                ║  2. View grades                  ║
                ║  3. View statistics              ║
                ║  4. Search student               ║
                ║  5. Exit                         ║
                ╚══════════════════════════════════╝
                """;

        int currentSelection = 0;
        boolean running = true;

        while (running) {
            System.out.println(menu);
            System.out.print("Please select an option: ");

            // Ask for selection input
            Scanner scanner = new Scanner(System.in);
            try {
                currentSelection = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please try again.");
                continue;
            }

            // Handle selection
            switch (currentSelection) {
                case 1:
                    registerStudent();
                    break;
                case 2:
                    viewGrades();
                    break;
                case 3:
                    viewStatistics();
                    break;
                case 4:
                    searchStudent();
                    break;
                case 5:
                    running = false;
                    break;
                default:
                    System.out.println("Unknown selection. Please try again.");
                    break;
            }
        }
    }

    private static void registerStudent() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Name: ");
        String name = scanner.nextLine();

        double grade = -1;

        while (grade < 0 || grade > 100 ) {
            System.out.print("Grade (0 - 100): ");
            try {
                grade = scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please try again.");
            }
        }
        students.put(name, grade);
    }

    private static void viewGrades() {
        students.forEach((name, grade) -> {
           System.out.println("Name: " + name + " | Grade: " + grade);
        });
    }

    private static void viewStatistics() {
        System.out.println("Student statistics:");
        System.out.println("- Highest Grade: " + highestGrade());
        System.out.println("- Lowest Grade: " + lowestGrade());
        System.out.println("- Average Grade: " + calculateAverage());
        System.out.println("- Passed: " + countPassed());

    }

    private static void searchStudent() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Name: ");
        String name = scanner.nextLine();

        if (students.containsKey(name)) {
            System.out.println("Student " + name + " | grade: " + students.get(name) + " | " + getStatus(name));
        } else  {
            System.out.println("Student " + name + " not found.");
        }
    }

    private static double highestGrade() {
        double highestGrade = 0;

        for (var grade : students.values()) {
            if (grade > highestGrade) highestGrade = grade;
        }
        return highestGrade;
    }

    private static double lowestGrade() {
        if (students.isEmpty()) { return 0; }
        double lowestGrade = 100;
        for  (var grade : students.values()) {
            if (grade < lowestGrade) lowestGrade = grade;
        }
        return lowestGrade;
    }

    private static double sumGrades() {
        if  (students.isEmpty()) { return 0; }
        return students.values().stream().reduce(Double::sum).get();
    }

    private static double calculateAverage() {
        return sumGrades() / students.size();
    }

    private static long countPassed() {
        return students.values().stream().filter(grade -> grade >= PASSING_GRADE).count();
    }

    private static String getStatus(String name) {
        if  (students.containsKey(name)) {
            return students.get(name) >= PASSING_GRADE ? "Passed" : "Failed";
        }
        return "Student not found";
    }
}