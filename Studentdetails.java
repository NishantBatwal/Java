public class Studentdetails {
    public static void main(String[] args) {
        StudentResult student1 = new StudentResult();
        StudentResult student2 = new StudentResult();

        student1.name = "Nishant";
        student1.rollNo = "03";
        student1.marks1 = 85;
        student1.marks2 = 90;

        student2.name = "Amey";
        student2.rollNo = "22";
        student2.marks1 = 92;
        student2.marks2 = 88;

        System.out.println("Student Name: " + student1.name);
        System.out.println("Roll Number: " + student1.rollNo);
        System.out.println("Marks in Subject 1: " + student1.marks1);
        System.out.println("Marks in Subject 2: " + student1.marks2);

        System.out.println("\nStudent Name: " + student2.name);
        System.out.println("Roll Number: " + student2.rollNo);
        System.out.println("Marks in Subject 1: " + student2.marks1);
        System.out.println("Marks in Subject 2: " + student2.marks2);
    }
    
}
