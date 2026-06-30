import java.util.Scanner;

public class Arraydemo14 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        System.out.print("Enter the first string: ");
        String firstStr = scanner.nextLine();

        System.out.print("Enter the string to append: ");
        String appendStr = scanner.nextLine();


        StringBuilder sb = new StringBuilder(firstStr);

        sb.append(appendStr);
        System.out.println("After Append: " + sb.toString());

        System.out.print("\nEnter a word to insert: ");
        String wordToInsert = scanner.nextLine();

        System.out.print("Enter the index position to insert at (0 to " + sb.length() + "): ");
        int index = scanner.nextInt();
        scanner.nextLine();


        if (index >= 0 && index <= sb.length()) {
            sb.insert(index, wordToInsert);
            System.out.println("After Insertion: " + sb.toString());
        } else {
            System.out.println("Invalid index! Skipping insertion.");
        }

        // 3. Reverse the final string
        sb.reverse();
        System.out.println("\nFinal Reversed String: " + sb.toString());


        scanner.close();
    }
}