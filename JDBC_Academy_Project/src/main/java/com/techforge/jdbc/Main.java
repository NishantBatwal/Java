
package com.techforge.jdbc;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static StudentDAO dao = new StudentDAO();

    static String getText(String message) {
        while (true) {
            System.out.print(message);
            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Field cannot be empty!");
        }
    }

    static int getNumber(String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(sc.nextLine());

                if (value <= 0) {
                    System.out.println("Enter a positive number!");
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {
                System.out.println("Enter numeric values only!");
            }
        }
    }

    static void addStudent() {
        try {
            String name = getText("Enter Student Name: ");
            String email = getText("Enter Email: ");
            String phone = getText("Enter Phone: ");
            int age = getNumber("Enter Age: ");
            int courseId = getNumber("Enter Course ID: ");

            if (age > 120) {
                System.out.println("Invalid age!");
                return;
            }

            if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
                System.out.println("Invalid email format!");
                return;
            }

            Student s = new Student(
                name, email, phone, age, courseId
            );

            dao.addStudent(s);

        } catch (SQLException e) {
            handleSQLException(e);
        }
    }

    static void displayStudents() {
        try {
            List<Student> list = dao.getAllStudents();

            if (list.isEmpty()) {
                System.out.println("No student records found!");
                return;
            }

            System.out.println("\n========== STUDENT RECORDS ==========");

            for (Student s : list) {
                System.out.println("ID       : " + s.getStudentId());
                System.out.println("Name     : " + s.getFullName());
                System.out.println("Email    : " + s.getEmail());
                System.out.println("Phone    : " + s.getPhone());
                System.out.println("Age      : " + s.getAge());
                System.out.println("Course ID: " + s.getCourseId());
                System.out.println("-------------------------------------");
            }

        } catch (SQLException e) {
            handleSQLException(e);
        }
    }

    static void searchStudent() {
        try {
            int id = getNumber("Enter Student ID to search: ");

            Student s = dao.findById(id);

            if (s == null) {
                System.out.println("Student not found!");
            } else {
                System.out.println("\nStudent Found!");
                System.out.println("ID       : " + s.getStudentId());
                System.out.println("Name     : " + s.getFullName());
                System.out.println("Email    : " + s.getEmail());
                System.out.println("Phone    : " + s.getPhone());
                System.out.println("Age      : " + s.getAge());
                System.out.println("Course ID: " + s.getCourseId());
            }

        } catch (SQLException e) {
            handleSQLException(e);
        }
    }

    static void updateStudent() {
        try {
            int id = getNumber("Enter Student ID to update: ");

            Student oldStudent = dao.findById(id);

            if (oldStudent == null) {
                System.out.println("Student not found!");
                return;
            }

            System.out.println("Enter Updated Details:");

            String name = getText("Enter New Name: ");
            String email = getText("Enter New Email: ");
            String phone = getText("Enter New Phone: ");
            int age = getNumber("Enter New Age: ");
            int courseId = getNumber("Enter New Course ID: ");

            if (age > 120) {
                System.out.println("Invalid age!");
                return;
            }

            if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
                System.out.println("Invalid email format!");
                return;
            }

            Student s = new Student(
                id, name, email, phone, age, courseId
            );

            if (dao.updateStudent(s)) {
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("Student not found!");
            }

        } catch (SQLException e) {
            handleSQLException(e);
        }
    }

    static void deleteStudent() {
        try {
            int id = getNumber("Enter Student ID to delete: ");

            if (dao.deleteStudent(id)) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student not found!");
            }

        } catch (SQLException e) {
            handleSQLException(e);
        }
    }

    static void handleSQLException(SQLException e) {
        if ("23000".equals(e.getSQLState())) {
            System.out.println(
                "Error: Duplicate email or invalid course ID!"
            );
        } else {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== ACADEMY STUDENT MANAGEMENT =====");
            System.out.println("1. Add Student");
            System.out.println("2. List All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            try {
                System.out.print("Enter Your Choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addStudent();
                        break;

                    case 2:
                        displayStudents();
                        break;

                    case 3:
                        searchStudent();
                        break;

                    case 4:
                        updateStudent();
                        break;

                    case 5:
                        deleteStudent();
                        break;

                    case 6:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Enter a valid menu number!");
                choice = 0;
            }

        } while (choice != 6);

        sc.close();
    }
}
