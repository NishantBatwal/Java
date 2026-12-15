
import java.util.Scanner;

class StringToIntDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        String input = sc.nextLine();

        try {
            int number = Integer.parseInt(input);

            System.out.println("Converted Integer: " + number);
            System.out.println("Square: " + (number * number));

        } catch (NumberFormatException e) {
            System.out.println("Invalid Input! Please enter a valid integer.");
        }

        sc.close();
    }
}
