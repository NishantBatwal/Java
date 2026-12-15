
import java.util.Scanner;

class OrderStatusDemo {

    enum OrderStatus {
        PLACED, SHIPPED, DELIVERED, CANCELLED
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Available Order Status:");
        for (OrderStatus status : OrderStatus.values()) {
            System.out.println(status);
        }

        System.out.print("\nEnter Order Status: ");
        String input = sc.nextLine();

        try {
            OrderStatus status = OrderStatus.valueOf(input.toUpperCase());

            System.out.println("Valid Order Status: " + status);

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Order Status! Please enter a valid status.");
        }

        sc.close();
    }
}
