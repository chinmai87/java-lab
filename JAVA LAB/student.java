import java.util.Scanner;

public class student {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] marks = new int[5];

        System.out.println("Enter 5 marks:");
        for (int i = 0; i < marks.length; i++) {
            System.out.print("Marks " + (i + 1) + ": ");
            marks[i] = scanner.nextInt();
        }

        double avg = 0;
        int highest = marks[0];

        System.out.println("\nArray elements:");
        for (int mark : marks) {
            System.out.print(mark + " ");
            avg += mark;
            if (mark > highest) {
                highest = mark;
            }
        }
        System.out.println();

        avg /= marks.length;
        System.out.println("\nAverage marks: " + avg);
        System.out.println("Highest marks: " + highest);

        System.out.println("Marks above average:" + avg);
        for (int mark : marks) {
            if (mark > avg) {
                System.out.print(mark + " ");
            }
        }

        System.out.println();
        scanner.close();
    }
}