import java.util.Scanner;

public class Arraydemo13 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        System.out.print("Enter a string: ");
        String original = scanner.nextLine();


        int vowelCount = 0;
        int consonantCount = 0;


        String lowerCaseStr = original.toLowerCase();


        for (int i = 0; i < lowerCaseStr.length(); i++) {
            char ch = lowerCaseStr.charAt(i);

            // Check if the character is an alphabet letter
            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowelCount++;
                } else {
                    consonantCount++;
                }
            }
        }

        // 3. Reverse 
        String reversed = "";
        for (int i = original.length() - 1; i >= 0; i--) {
            reversed += original.charAt(i);
        }


        System.out.println("\n--- Results ---");
        System.out.println("Vowels count: " + vowelCount);
        System.out.println("Consonants count: " + consonantCount);
        System.out.println("Reversed string: " + reversed);


        scanner.close();
    }
}