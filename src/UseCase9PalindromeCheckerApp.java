import java.util.Scanner;

public class UseCase9PalindromeCheckerApp {

    // Recursive method to check palindrome
    private static boolean isPalindrome(String str, int start, int end) {
        // Base condition: if pointers cross or meet, it's a palindrome
        if (start >= end) {
            return true;
        }

        // Compare characters at start and end
        if (str.charAt(start) != str.charAt(end)) {
            return false;
        }

        // Recur for the remaining substring
        return isPalindrome(str, start + 1, end - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask user to enter a string
        System.out.print("Enter a string to check for palindrome using recursion: ");
        String input = scanner.nextLine();

        // Call recursive method
        boolean result = isPalindrome(input, 0, input.length() - 1);

        // Print result
        if (result) {
            System.out.println("The string \"" + input + "\" is a palindrome.");
        } else {
            System.out.println("The string \"" + input + "\" is NOT a palindrome.");
        }

        scanner.close();
    }
}