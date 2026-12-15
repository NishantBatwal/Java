public class Employee {
    public static void main(String[] args) {
        EmployeeDetails employee1 = new EmployeeDetails();
        EmployeeDetails employee2 = new EmployeeDetails();

        employee1.name = "John";
        employee1.id = "E001";
        employee1.salaray = 50000;

        employee2.name = "Jane";
        employee2.id = "E002";
        employee2.salary = 60000;

        System.out.println("Employee Name: " + employee1.name);
        System.out.println("Employee ID: " + employee1.id);
        System.out.println("Salary: " + employee1.salary);

        System.out.println("\nEmployee Name: " + employee2.name);
        System.out.println("Employee ID: " + employee2.id);
        System.out.println("Salary: " + employee2.salary);
    }
    
}
