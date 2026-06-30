import java.util.Scanner;

public class DataTypesInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an Integer: ");
        int intValue = sc.nextInt();

        System.out.print("Enter a Float: ");
        float floatValue = sc.nextFloat();

        System.out.print("Enter a Double: ");
        double doubleValue = sc.nextDouble();

        System.out.print("Enter a Boolean (true/false): ");
        boolean boolValue = sc.nextBoolean();

        System.out.print("Enter a Character: ");
        char charValue = sc.next().charAt(2);

        System.out.print("Enter a String: ");
        String stringValue = sc.next();

        System.out.println("\n--- Entered Values ---");
        System.out.println("Integer: " + intValue);
        System.out.println("Float: " + floatValue);
        System.out.println("Double: " + doubleValue);
        System.out.println("Character: " + charValue);
        System.out.println("Boolean: " + boolValue);
        System.out.println("String: " + stringValue);

        sc.close();
    }
}