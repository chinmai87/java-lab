class Employee1 {
    String name;
    double salary;

    static int totalEmployees = 0;

    Employee1(String name, double salary) {
        this.name = name;
        this.salary = salary;
        totalEmployees++;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    static void displayTotalEmployees() {
        System.out.println("Total Employees: " + totalEmployees);
    }

    public static void main(String[] args) {

        Employee e1 = new Employee("Alice", 30000);
        Employee e2 = new Employee("Bob", 40000);
        Employee e3 = new Employee("Charlie", 50000);

        e1.displayDetails();
        System.out.println();

        e2.displayDetails();
        System.out.println();

        e3.displayDetails();

        Employee.displayTotalEmployees();
    }
}