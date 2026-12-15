
class Rectanglemethods {
    int length;
    int breadth;

    // Method to calculate area
    void calculateArea() {
        int area = length * breadth;
        System.out.println("Area: " + area);
    }

    // Method to calculate perimeter
    void calculatePerimeter() {
        int perimeter = 2 * (length + breadth);
        System.out.println("Perimeter: " + perimeter);
    }
}

public class RectangleMain {
    public static void main(String[] args) {

        // First Rectangle Object
        Rectanglemethods r1 = new Rectanglemethods();
        r1.length = 100;
        r1.breadth = 5;

        // Second Rectangle Object
        Rectanglemethods r2 = new Rectanglemethods();
        r2.length = 20;
        r2.breadth = 10;

        // Display first rectangle results
        System.out.println("Rectangle 1:");
        r1.calculateArea();
        r1.calculatePerimeter();

        System.out.println("-------------------");

        // Display second rectangle results
        System.out.println("Rectangle 2:");
        r2.calculateArea();
        r2.calculatePerimeter();
    }
}
