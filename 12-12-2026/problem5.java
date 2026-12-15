import java.util.ArrayList;
import java.util.List;

class Person {
    private String name;
    private String email;
    private String phone;

    public Person(String name, String email, String phone) {
        if (name == null || name.trim().isEmpty() || email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid Data: Name and Email cannot be blank.");
        }
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + (phone != null ? phone : "N/A"));
    }

    public String getProfileSummary() {
        return String.format("[%s] - %s", name, email);
    }
}

class Student extends Person {
    private String studentId;
    private String enrolledCourse;

    public Student(String name, String email, String phone, String studentId, String enrolledCourse) {
        super(name, email, phone);
        this.studentId = studentId;
        this.enrolledCourse = enrolledCourse;
    }

    @Override
    public void displayDetails() {
        System.out.println("=== Student Details ===");
        super.displayDetails();
        System.out.println("Student ID: " + studentId);
        System.out.println("Enrolled Course: " + enrolledCourse);
        System.out.println();
    }

    @Override
    public String getProfileSummary() {
        return super.getProfileSummary() + " | Role: Student (ID: " + studentId + ")";
    }
}

class Trainer extends Person {
    private String trainerId;
    private String specialization;

    public Trainer(String name, String email, String phone, String trainerId, String specialization) {
        super(name, email, phone);
        this.trainerId = trainerId;
        this.specialization = specialization;
    }

    @Override
    public void displayDetails() {
        System.out.println("=== Trainer Details ===");
        super.displayDetails();
        System.out.println("Trainer ID: " + trainerId);
        System.out.println("Specialization: " + specialization);
        System.out.println();
    }

    @Override
    public String getProfileSummary() {
        return super.getProfileSummary() + " | Role: Trainer (Specialization: " + specialization + ")";
    }
}

public class problem5 {
    public static void main(String[] args) {
        List<Person> academyMembers = new ArrayList<>();

        try {
            academyMembers.add(new Student("Alice Smith", "alice@academy.com", "555-0192", "S101", "Computer Science"));
            academyMembers.add(new Student("Bob Jones", "bob@academy.com", "555-0143", "S102", "Data Analytics"));

            academyMembers.add(new Trainer("Dr. Sarah Jenkins", "sarah.j@academy.com", "555-0100", "T201", "Java Development"));
            academyMembers.add(new Trainer("Prof. Alan Turing", "alan.t@academy.com", "555-0111", "T202", "Artificial Intelligence"));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("--- DISPLAYING DETAILS ---");

        for (Person p : academyMembers) {
            p.displayDetails();
        }

        System.out.println("--- PROFILE SUMMARIES (STRETCH GOAL) ---");

        for (Person p : academyMembers) {
            System.out.println(p.getProfileSummary());
        }

        System.out.println();

        System.out.println("--- TESTING INVALID DATA VALIDATION ---");

        try {
            Student invalidStudent = new Student("", "invalid@academy.com", "123-456", "S103", "Math");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught Expected Error: " + e.getMessage());
        }
    }
}