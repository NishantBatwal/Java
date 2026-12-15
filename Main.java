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

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student();
        s1.name = "Amey";
        s1.rollno = 101;
        s1.branch = "AIML";

        Student s2 = new Student();
        s2.name = "Nishant";
        s2.rollno = 102;
        s2.branch = "Computer";

        System.out.println("Student 1 Details:");
        s1.display();

        System.out.println("Student 2 Details:");
        s2.display();
    }
}