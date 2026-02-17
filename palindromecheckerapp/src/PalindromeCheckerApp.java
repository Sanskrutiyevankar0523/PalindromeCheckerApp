public class PalindromeCheckerApp {
    /**
     * Use Case 1: Application Entry and Welcome Message
     * This class represents the entry point of the
     * Palindrome Checker Management System
     * At this stage the application:
     * -Starts execution from the main() methode
     * -Displays a welcome message
     * -Shows the application version
     *
     * @param args
     */
    public static void main(String[] args) {
        //hardcoded string
        String input = "madam";
        String reversed = "";

        for (int i = input.length() - 1; i >= 0; i--) reversed = reversed + input.charAt(i); //String concatenation
        //Compare original and reversed using equals()
        boolean isPalindrome = input.equals(reversed);
        System.out.println("It is a Palindrome?: "+isPalindrome);
    }

}
