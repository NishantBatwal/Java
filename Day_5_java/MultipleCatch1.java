
public class MultipleCatch1 {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30};

        try {
            int a = 10, b = 0;

            int result = a / b;
            System.out.println("Result: " + result);

            System.out.println(arr[5]);
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero!");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index!");
        }

        System.out.println("Program completed.");
    }
}
