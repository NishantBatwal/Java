
import java.util.Scanner;

public class Problem3 {

    static int total(int marks[]) {
        int sum = 0;

        for (int i = 0; i < marks.length; i++) {
            sum += marks[i];
        }

        return sum;
    }

    static double average(int marks[]) {
        return total(marks) / 5.0;
    }

    static boolean passCheck(int marks[]) {
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] < 35) {
                return false;
            }
        }

        return true;
    }

    static String grade(double avg, boolean pass) {

        if (!pass) {
            return "F";
        } else if (avg >= 85) {
            return "A";
        } else if (avg >= 70) {
            return "B";
        } else if (avg >= 55) {
            return "C";
        } else {
            return "D";
        }
    }

    static void highestLowest(int marks[], String subjects[]) {

        int highest = 0;
        int lowest = 0;

        for (int i = 1; i < marks.length; i++) {

            if (marks[i] > marks[highest]) {
                highest = i;
            }

            if (marks[i] < marks[lowest]) {
                lowest = i;
            }
        }

        System.out.println("Highest Subject: " + subjects[highest] + " (" + marks[highest] + ")");
        System.out.println("Lowest Subject: " + subjects[lowest] + " (" + marks[lowest] + ")");
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        String subjects[] = {
            "Java",
            "Database",
            "Web Technology",
            "Computer Networks",
            "Software Testing"
        };

        int marks[] = new int[5];

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        for (int i = 0; i < marks.length; i++) {

            System.out.print("Enter " + subjects[i] + " Marks: ");
            marks[i] = sc.nextInt();

            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid Marks! Enter between 0 and 100.");
                i--;
            }
        }

        int sum = total(marks);
        double avg = average(marks);
        boolean pass = passCheck(marks);
        String resultGrade = grade(avg, pass);

        System.out.println("\n===== STUDENT RESULT =====");

        System.out.println("Student Name: " + name);
        System.out.println("Total Marks: " + sum);
        System.out.printf("Average Marks: %.2f%n", avg);

        if (pass) {
            System.out.println("Status: PASS");
        } else {
            System.out.println("Status: FAIL");
        }

        System.out.println("Grade: " + resultGrade);

        highestLowest(marks, subjects);

        sc.close();
    }
}
