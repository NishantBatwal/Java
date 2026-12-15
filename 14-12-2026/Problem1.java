
import java.util.Scanner;

class InvalidPaymentException extends Exception {
    InvalidPaymentException(String message) {
        super(message);
    }
}

public class Problem1 {

    static Scanner sc = new Scanner(System.in);

    static double getValidInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                double value = Double.parseDouble(sc.nextLine());

                if (value < 0) {
                    throw new InvalidPaymentException(
                        "Negative values are not allowed!"
                    );
                }

                return value;

            } catch (NumberFormatException e) {
                System.out.println("Error: Enter numeric values only!");
            } catch (InvalidPaymentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    static double calculatePayment(double fee, double paid)
            throws InvalidPaymentException {

        if (paid <= 0) {
            throw new InvalidPaymentException(
                "Payment must be greater than zero!"
            );
        }

        if (paid > fee) {
            throw new InvalidPaymentException(
                "Payment cannot be greater than outstanding fee!"
            );
        }

        return fee - paid;
    }

    static void displayReceipt(String id, String name,
                               double fee, double totalPaid) {

        double balance = fee - totalPaid;
        String status;

        if (balance == 0) {
            status = "Paid";
        } else if (totalPaid > 0) {
            status = "Partially Paid";
        } else {
            status = "Pending";
        }

        System.out.println("\n====== PAYMENT RECEIPT ======");
        System.out.println("Student ID     : " + id);
        System.out.println("Student Name   : " + name);
        System.out.println("Course Fee     : " + fee);
        System.out.println("Total Paid     : " + totalPaid);
        System.out.println("Remaining Fee  : " + balance);
        System.out.println("Payment Status : " + status);
        System.out.println("=============================");
    }

    public static void main(String[] args) {

        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        double fee = getValidInput("Enter Course Fee: ");

        double totalPaid = 0;

        while (totalPaid < fee) {

            System.out.println("\nOutstanding Fee: " + (fee - totalPaid));

            double payment = getValidInput("Enter Amount to Pay: ");

            try {
                double balance = calculatePayment(
                    fee - totalPaid, payment
                );

                totalPaid += payment;

                System.out.println("Payment Successful!");
                System.out.println("Remaining Balance: " + balance);

                displayReceipt(id, name, fee, totalPaid);

            } catch (InvalidPaymentException e) {
                System.out.println("Payment Failed: " + e.getMessage());
            }

            if (totalPaid < fee) {
                System.out.print("\nDo you want to pay another installment? (yes/no): ");
                String choice = sc.nextLine();

                if (!choice.equalsIgnoreCase("yes")) {
                    break;
                }
            }
        }

        System.out.println("\nThank you!");
    }
}
