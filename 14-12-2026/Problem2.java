
import java.io.*;
import java.util.*;

class Student {
    int id;
    String name;
    String email;
    String course;

    Student(int id, String name, String email, String course) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    public String toString() {
        return id + "," + name + "," + email + "," + course;
    }
}

public class Problem2 {

    static Scanner sc = new Scanner(System.in);
    static String fileName = "students.txt";

    static void addRecord() {
        try {
            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());

            if (id <= 0) {
                System.out.println("ID must be positive!");
                return;
            }

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            if (name.isBlank() || email.isBlank() || course.isBlank()) {
                System.out.println("Fields cannot be empty!");
                return;
            }

            if (name.contains(",") || email.contains(",") || course.contains(",")) {
                System.out.println("Commas are not allowed in input!");
                return;
            }

            Student s = new Student(id, name, email, course);

            FileWriter fw = new FileWriter(fileName, true);
            fw.write(s.toString() + "\n");
            fw.close();

            System.out.println("Student record added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID! Enter numbers only.");
        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
    }

    static void viewRecords() {
        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("No student records found!");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            boolean found = false;

            System.out.println("\nSTUDENT RECORDS");

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",", -1);

                if (data.length == 4) {
                    System.out.println("ID     : " + data[0]);
                    System.out.println("Name   : " + data[1]);
                    System.out.println("Email  : " + data[2]);
                    System.out.println("Course : " + data[3]);
                    found = true;
                }
            }

            if (!found) {
                System.out.println("No student records found!");
            }

        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
    }

    static void searchByID() {
        try {
            System.out.print("Enter Student ID to search: ");
            int searchID = Integer.parseInt(sc.nextLine());

            if (searchID <= 0) {
                System.out.println("ID must be positive!");
                return;
            }

            File file = new File(fileName);

            if (!file.exists()) {
                System.out.println("No student records found!");
                return;
            }

            boolean found = false;

            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;

                while ((line = br.readLine()) != null) {
                    String[] data = line.split(",", -1);

                    if (data.length == 4 && data[0].equals(String.valueOf(searchID))) {
                        System.out.println("\nStudent Found!");
                        System.out.println("ID     : " + data[0]);
                        System.out.println("Name   : " + data[1]);
                        System.out.println("Email  : " + data[2]);
                        System.out.println("Course : " + data[3]);
                        found = true;
                        break;
                    }
                }
            }

            if (!found) {
                System.out.println("Student record not found!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID! Enter numbers only.");
        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\nSTUDENT RECORD FILE MANAGER");
            System.out.println("1. Add Record");
            System.out.println("2. View All Records");
            System.out.println("3. Search By ID");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        addRecord();
                        break;

                    case 2:
                        viewRecords();
                        break;

                    case 3:
                        searchByID();
                        break;

                    case 4:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid numeric choice!");
                choice = 0;
            }

        } while (choice != 4);
    }
}
