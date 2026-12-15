public class Rectanglewithoverloadedconstructor {
    int length;
    int breadth;

    Rectanglewithoverloadedconstructor() {
        length = 10;
        breadth = 20;
    }

    Rectanglewithoverloadedconstructor(int l, int b) {
        length = l;
        breadth = b;
    }

    public void area() {
        System.out.println("Area is : " + (length * breadth));
    }

    public static void main(String args[]) {
        Rectanglewithoverloadedconstructor obj1 = new Rectanglewithoverloadedconstructor();
        obj1.area();

        Rectanglewithoverloadedconstructor obj2 = new Rectanglewithoverloadedconstructor(30, 40);
        obj2.area();
    }   
    
}
