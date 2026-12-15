
class Calculatortwo {

    void add(double a, double b) {
        System.out.println("Addition: " + (a + b));
    }

    void subtract(double a, double b) {
        System.out.println("Subtraction: " + (a - b));
    }

    void multiply(double a, double b) {
        System.out.println("Multiplication: " + (a * b));
    }

    void divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Division by zero is not allowed.");
        } else {
            System.out.println("Division: " + (a / b));
        }
    }
}

public class Calcmain {
    public static void main(String[] args) {

        Calculatortwo c = new Calculatortwo();

        double num1 = 20;
        double num2 = 10;

        c.add(num1, num2);
        c.subtract(num1, num2);
        c.multiply(num1, num2);
        c.divide(num1, num2);
        c.divide(num1, 0);
    }
}
