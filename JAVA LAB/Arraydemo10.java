import java.util.Scanner;

public class Arraydemo10 {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);

        // 1. Get the size of the array from the user
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();

        // Initialize a variable-size array using the user's input
        int[] numbers = new int[size];

        // 2. Read the elements of the array from the user
        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element at index " + i + ": ");
            numbers[i] = scanner.nextInt();
        }

        // 3. Display only the even numbers stored in the array
        System.out.println("\nThe even numbers in the array are:");
        boolean foundEven = false;
        for (int i = 0; i < size; i++) {

            if (numbers[i] % 2 == 0) {
                System.out.print(numbers[i] + " ");
                foundEven = true;
            }
        }


        if (!foundEven) {
            System.out.print("None");
        }

        System.out.println();


        scanner.close();
    }
}