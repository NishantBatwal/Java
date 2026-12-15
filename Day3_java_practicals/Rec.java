
class Rectangle {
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

public class Rec {
    public static void main(String[] args) {

        // First Rectangle Object
        Rectangle r1 = new Rectangle();
        r1.length = 100;
        r1.breadth = 5;

        // Second Rectangle Object
        Rectangle r2 = new Rectangle();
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
