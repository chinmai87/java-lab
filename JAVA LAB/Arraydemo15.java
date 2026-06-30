import java.util.Scanner;
import java.util.StringTokenizer;

public class Arraydemo15 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        System.out.print("Enter a sentence: ");
        String sentence = scanner.nextLine();


        StringTokenizer tokenizer = new StringTokenizer(sentence);


        int totalWords = tokenizer.countTokens();
        System.out.println("\nTotal number of words: " + totalWords);


        System.out.println("\nWords and their lengths:");
        while (tokenizer.hasMoreTokens()) {

            String currentWord = tokenizer.nextToken();


            System.out.println(currentWord + " (Length: " + currentWord.length() + ")");
        }


        scanner.close();
    }
}