
class Product {

    char name;
    int price;

    Product() {
        name = 'X';
        price = 0;
    }

    Product(char name) {
        this.name = name;
        this.price = 0;
    }

    Product(char name, int price) {
        this.name = name;
        this.price = price;
    }

    void display() {
        System.out.println("Product Name: " + name);
        System.out.println("Product Price: " + price);
    }

    public static void main(String[] args) {

        Product p1 = new Product();
        Product p2 = new Product('A');
        Product p3 = new Product('B', 100);

        p1.display();
        p2.display();
        p3.display();
    }
}
