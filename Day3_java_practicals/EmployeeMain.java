
class Employee {
    int employeeid;
    String name;
    double salary;
    void displayDetails() {
        System.out.println("Employee ID: " + employeeid);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("----------------------");
    }
}

public class EmployeeMain {
    public static void main(String[] args) {

        Employee e1 = new Employee();
        e1.employeeid = 101;
        e1.name = "nishant";
        e1.salary = 30000;

        Employee e2 = new Employee();
        e2.employeeid = 102;
        e2.name = "Amey";
        e2.salary = 45000;
        
        System.out.println("Employee 1 Details:");
        e1.displayDetails();

        System.out.println("Employee 2 Details:");
        e2.displayDetails();
    }
}
