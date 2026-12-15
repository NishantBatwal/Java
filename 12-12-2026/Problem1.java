import java.util.Scanner;

public class Problem1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String choice="Y";

        do {

            System.out.print("Enter Participant Name: ");
            String name = sc.nextLine();

            if (name.trim().isEmpty()) {
                System.out.println("Invalid Name! Name cannot be blank.");
                continue;
            }

            System.out.print("Enter Number of Seats (1-20): ");
            int seats = sc.nextInt();
            sc.nextLine();

            if (seats < 1 || seats > 20) {
                System.out.println("Invalid Seat Count!");
                continue;
            }

            System.out.println("Select Ticket Category:");
            System.out.println("1. Student - Rs.1200 per seat");
            System.out.println("2. Professional - Rs.2000 per seat");
            System.out.print("Enter Category: ");

            int category = sc.nextInt();
            sc.nextLine();

            double price;
            String categoryName;

            switch (category) {
                case 1:
                    price = 1200;
                    categoryName = "Student";
                    break;

                case 2:
                    price = 2000;
                    categoryName = "Professional";
                    break;

                default:
                    System.out.println("Invalid Category!");
                    continue;
            }

            System.out.print("Early Bird Discount Available? (Y/N): ");
            String earlyBird = sc.nextLine();

            if (!earlyBird.equalsIgnoreCase("Y") &&
                !earlyBird.equalsIgnoreCase("N")) {
                System.out.println("Invalid Input!");
                continue;
            }

            double subtotal = price * seats;
            double earlyDiscount = 0;
            double groupDiscount = 0;

            if (earlyBird.equalsIgnoreCase("Y")) {
                earlyDiscount = subtotal * 0.10;
            }

            double amountAfterEarly = subtotal - earlyDiscount;

            if (seats >= 5) {
                groupDiscount = amountAfterEarly * 0.05;
            }

            double taxableAmount = amountAfterEarly - groupDiscount;
            double gst = taxableAmount * 0.18;
            double finalAmount = taxableAmount + gst;

            System.out.println("Participant Name : " + name);
            System.out.println("Ticket Category  : " + categoryName);
            System.out.println("Number of Seats  : " + seats);
            System.out.printf("Ticket Subtotal  : Rs. %.2f%n", subtotal);
            System.out.printf("Early Bird Discount: Rs. %.2f%n", earlyDiscount);
            System.out.printf("Group Discount   : Rs. %.2f%n", groupDiscount);
            System.out.printf("Taxable Amount   : Rs. %.2f%n", taxableAmount);
            System.out.printf("GST (18%%)        : Rs. %.2f%n", gst);
            System.out.printf("Final Payable    : Rs. %.2f%n", finalAmount);

            System.out.print("\nDo you want another registration? (Y/N): ");
            choice = sc.nextLine();

        } while (choice.equalsIgnoreCase("Y"));

        System.out.println("Thank You! Workshop Registration Closed.");

        sc.close();
    }
}