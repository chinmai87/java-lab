class Employee {
    private static String employeeName = "John Doe";

    static class EmployeeDetails {
        private int employeeId;
        private String employeePosition;
        private double employeeSalary;

        public EmployeeDetails(int employeeId, String employeePosition, double employeeSalary) {
            this.employeeId = employeeId;
            this.employeePosition = employeePosition;
            this.employeeSalary = employeeSalary;
        }

        public void displayEmployeeDetails() {
            System.out.println("--- Employee Details ---");
            System.out.println("Employee ID: " + employeeId);
            System.out.println("Employee Name: " + employeeName);
            System.out.println("Position: " + employeePosition);
            System.out.println("Salary: INR " + employeeSalary);
            System.out.println("Available at: " + employeeName);
        }
    }
}

public class prg9 {
    public static void main(String[] args) {
        Employee.EmployeeDetails employee1 = new Employee.EmployeeDetails(101, "Software Engineer", 75000.00);

        employee1.displayEmployeeDetails();    }
}