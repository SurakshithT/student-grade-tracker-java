import java.util.Scanner;

class Student {
    private final String name;
    private final int[] marks;

    Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    int total() {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return sum;
    }

    double percentage() {
        return total() / (double) marks.length;
    }

    String grade() {
        double p = percentage();
        if (p >= 90) return "A+";
        if (p >= 80) return "A";
        if (p >= 70) return "B";
        if (p >= 60) return "C";
        if (p >= 50) return "D";
        return "Needs Improvement";
    }

    void printReport() {
        System.out.println("\n--- Report Card ---");
        System.out.println("Name       : " + name);
        System.out.println("Total      : " + total() + " / " + (marks.length * 100));
        System.out.printf("Percentage : %.2f%%\n", percentage());
        System.out.println("Grade      : " + grade());
    }
}

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();

        int[] marks = new int[5];
        for (int i = 0; i < marks.length; i++) {
            while (true) {
                System.out.print("Enter mark for subject " + (i + 1) + ": ");
                int mark = scanner.nextInt();
                if (mark >= 0 && mark <= 100) {
                    marks[i] = mark;
                    break;
                }
                System.out.println("Please enter a mark between 0 and 100.");
            }
        }

        Student student = new Student(name, marks);
        student.printReport();
        scanner.close();
    }
}
