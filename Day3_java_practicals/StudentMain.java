
class Student {
    String name;
    int rollno;
    String branch;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollno);
        System.out.println("Branch: " + branch);
        System.out.println("-------------------");
    }
}

public class StudentMain {
    public static void main(String[] args) {

        Student s1 = new Student();
        s1.name = "Amey";
        s1.rollno = 75;
        s1.branch = "DS";

        Student s2 = new Student();
        s2.name = "Nishant";
        s2.rollno = 73;
        s2.branch = "DS";

        System.out.println("Student 1 Details:");
        s1.display();

        System.out.println("Student 2 Details:");
        s2.display();
    }
}
