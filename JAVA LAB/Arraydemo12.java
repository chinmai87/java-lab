import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Arraydemo12 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<String> students = new ArrayList<>();

        System.out.print("Enter the number of students: ");
        int totalStudents = scanner.nextInt();
        scanner.nextLine();


        System.out.println("Enter the names of " + totalStudents + " students:");
        for (int i = 0; i < totalStudents; i++) {
            System.out.print("Student " + (i + 1) + ": ");
            String name = scanner.nextLine();
            students.add(name);
        }

        Collections.sort(students);

        System.out.println("\nStudents sorted alphabetically:");
        for (String name : students) {
            System.out.println(name);
        }

        scanner.close();
    }
}