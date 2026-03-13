import java.util.Scanner;

public class UseCase3PalindromeCheckerApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask user to enter a string
        System.out.print("Enter a string to check for palindrome: ");
        String input = scanner.nextLine();

        // Initialize an empty string for reversed version
        String reversed = "";

        // Reverse the string using a for loop
        for (int i = input.length() - 1; i >= 0; i--) {
            reversed += input.charAt(i); // Concatenate each character
        }

        // Compare original string with reversed string
        if (input.equals(reversed)) {
            System.out.println("The string \"" + input + "\" is a palindrome.");
        } else {
            System.out.println("The string \"" + input + "\" is NOT a palindrome.");
        }

        scanner.close();
    }
}
