
import java.util.*;

class AcademyStudent {

    int studentId;
    String name;
    String email;
    String course;

    AcademyStudent(int studentId, String name, String email, String course) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    void display() {
        System.out.println("ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Course: " + course);
        System.out.println("----------------------");
    }
}

public class Problem6 {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<AcademyStudent> students = new ArrayList<>();

    static HashSet<String> emails = new HashSet<>();

    static HashMap<Integer, AcademyStudent> studentMap = new HashMap<>();

    static HashMap<String, Integer> courseCount = new HashMap<>();

    static void addStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (studentMap.containsKey(id)) {
            System.out.println("Student ID already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be blank!");
            return;
        }

        System.out.print("Enter Email: ");
        String email = sc.nextLine().trim().toLowerCase();

        if (email.isEmpty()) {
            System.out.println("Email cannot be blank!");
            return;
        }

        if (emails.contains(email)) {
            System.out.println("Email already exists!");
            return;
        }

        System.out.print("Enter Course Name: ");
        String course = sc.nextLine().trim();

        if (course.isEmpty()) {
            System.out.println("Course cannot be blank!");
            return;
        }

        AcademyStudent s = new AcademyStudent(id, name, email, course);

        students.add(s);
        emails.add(email);
        studentMap.put(id, s);

        courseCount.put(course, courseCount.getOrDefault(course, 0) + 1);

        System.out.println("Student Added Successfully!");
    }

    static void listStudents() {

        if (students.isEmpty()) {
            System.out.println("No Students Available!");
            return;
        }

        System.out.println("\n===== ALL STUDENTS =====");

        for (AcademyStudent s : students) {
            s.display();
        }
    }

    static void searchStudent() {

        System.out.print("Enter Student ID to Search: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (studentMap.containsKey(id)) {
            System.out.println("\nStudent Found!");
            studentMap.get(id).display();
        } else {
            System.out.println("Student Not Found!");
        }
    }

    static void countStudents() {

        System.out.println("Total Students: " + students.size());
    }

    static void courseWiseCount() {

        if (courseCount.isEmpty()) {
            System.out.println("No Course Records Available!");
            return;
        }

        System.out.println("\n===== COURSE WISE COUNT =====");

        for (String course : courseCount.keySet()) {
            System.out.println(course + " : " + courseCount.get(course));
        }
    }

    static void displayMenu() {

        System.out.println("\n===== COURSE ENROLMENT REGISTRY =====");
        System.out.println("1. Add Student");
        System.out.println("2. List All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Show Total Count");
        System.out.println("5. Course Wise Count");
        System.out.println("6. Exit");

        System.out.print("Enter Your Choice: ");
    }

    public static void main(String args[]) {

        int choice = 0;

        do {

            displayMenu();

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    listStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    countStudents();
                    break;

                case 5:
                    courseWiseCount();
                    break;

                case 6:
                    System.out.println("Thank You! Exiting Program.");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
