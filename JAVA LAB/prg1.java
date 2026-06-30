class Emp {
    int empId;
    String name;
    double salary;

    Emp(int empId) {
        this(empId, "CHINMAI", 85000.0);
    }

    Emp(int empId, String name) {
        this(empId, name, 85000.0);
    }

    Emp(int empId, String name, double salary) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("ID: " + empId + " | Name: " + name + " | Salary: " + salary);
    }
}

public class prg1 {
    public static void main(String[] args) {
        Emp e1 = new Emp(101);
        e1.display();
    }
}