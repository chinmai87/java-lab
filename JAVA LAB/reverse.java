import java.util.Scanner;

public class reverse {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] elements = new int[5];

        System.out.println("Enter 5 elements:");
        for (int i = 0; i < elements.length; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            elements[i] = scanner.nextInt();
        }

        System.out.println("\nElements in correct order:");
        for (int element : elements) {
            System.out.print(element + " ");
        }
        System.out.println();
        System.out.println("Elements in reverse order:");
        for (int i = elements.length - 1; i >= 0; i--) {
            System.out.print(elements[i] + " ");
        }
        System.out.println();
        scanner.close();
    }
}