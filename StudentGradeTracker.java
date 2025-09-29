import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    ArrayList<Integer> grades;

    Student(String name) {
        this.name = name;
        this.grades = new ArrayList<>();
    }

    void addGrade(int grade) {
        grades.add(grade);
    }

    double getAverage() {
        if (grades.isEmpty()) return 0;
        int sum = 0;
        for (int g : grades) sum += g;
        return (double) sum / grades.size();
    }

    int getHighest() {
        if (grades.isEmpty()) return 0;
        int max = grades.get(0);
        for (int g : grades) {
            if (g > max) max = g;
        }
        return max;
    }

    int getLowest() {
        if (grades.isEmpty()) return 0;
        int min = grades.get(0);
        for (int g : grades) {
            if (g < min) min = g;
        }
        return min;
    }

    void displayReport() {
        System.out.println("Student: " + name);
        System.out.println("Grades: " + grades);
        System.out.println("Average: " + getAverage());
        System.out.println("Highest: " + getHighest());
        System.out.println("Lowest: " + getLowest());
        System.out.println("---------------------------");
    }
}

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice;
        do {
            System.out.println("\n===== Student Grade Tracker Menu =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Reports");
            System.out.println("3. Search Student by Name");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("\nEnter student name: ");
                    String name = sc.nextLine();
                    Student student = new Student(name);

                    System.out.print("Enter number of subjects for " + name + ": ");
                    int subjects = sc.nextInt();

                    for (int j = 0; j < subjects; j++) {
                        System.out.print("Enter grade for subject " + (j + 1) + ": ");
                        int grade = sc.nextInt();
                        student.addGrade(grade);
                    }
                    sc.nextLine(); // consume newline
                    students.add(student);
                    System.out.println("✅ Student added successfully!");
                    break;

                case 2:
                    System.out.println("\n===== Student Grade Report =====");
                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        for (Student s : students) {
                            s.displayReport();
                        }
                    }
                    break;

                case 3:
                    System.out.print("\nEnter student name to search: ");
                    String searchName = sc.nextLine();
                    boolean found = false;

                    for (Student s : students) {
                        if (s.name.equalsIgnoreCase(searchName)) {
                            s.displayReport();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println(" Invalid choice. Please try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}