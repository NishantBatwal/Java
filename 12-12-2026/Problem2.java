import java.util.Scanner;
public class Problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double totalPayout = 0;
        for (int i = 1; i <= 3; i++) {
            System.out.println("\nTRAINER " + i + " DETAILS");
            System.out.print("Enter Trainer Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Base Salary: ");
            double salary = sc.nextDouble();
            if (salary <= 0) {
                System.out.println("Invalid Salary!");
                i--;
                sc.nextLine();
                continue;
            }
            System.out.print("Enter Working Days (1-31): ");
            int workingDays = sc.nextInt();
            if (workingDays < 1 || workingDays > 31) {
                System.out.println("Invalid Working Days!");
                i--;
                sc.nextLine();
                continue;
            }
            System.out.print("Enter Present Days: ");
            int presentDays = sc.nextInt();
            System.out.print("Enter Approved Paid Leave: ");
            int paidLeave = sc.nextInt();
            sc.nextLine();
            if (presentDays < 0 || paidLeave < 0 ||
                presentDays + paidLeave > workingDays) {
                System.out.println("Invalid Attendance Details!");
                i--;
                continue;
            }
            int payableDays = presentDays + paidLeave;
            double dailyRate = salary / workingDays;
            double attendance = (payableDays * 100.0) / workingDays;
            double grossPayable = dailyRate * payableDays;
            double penalty = 0;
            if (attendance < 75) {
                penalty = salary * 0.02;
            }
            double finalPayable = grossPayable - penalty;
            if (finalPayable < 0) {
                finalPayable = 0;
            }
            totalPayout += finalPayable;
            System.out.println("Trainer Name: " + name);
            System.out.printf("Daily Rate: Rs. %.2f%n", dailyRate);
            System.out.println("Payable Days: " + payableDays);
            System.out.printf("Attendance: %.2f%%%n", attendance);
            System.out.printf("Gross Payable: Rs. %.2f%n", grossPayable);
            System.out.printf("Penalty: Rs. %.2f%n", penalty);
            System.out.printf("Final Payable: Rs. %.2f%n", finalPayable);
        }
        System.out.println("\nTOTAL PAYOUT");
        System.out.printf("Total Salary Payout: Rs. %.2f%n", totalPayout);
        sc.close();
    }
}
