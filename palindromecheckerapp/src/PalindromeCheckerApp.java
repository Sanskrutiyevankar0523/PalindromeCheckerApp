 public class PalindromeCheckerApp {
    /**
     * Use Case 1: Application Entry and Welcome Message
     * This class represents the entry point of the
     * Palindrome Checker Management System
     * At this stage the application:
     * -Starts execution from the main() methode
     * -Displays a welcome message
     * -Shows the application version
     * @param args
     */
    public static void main(String[] args){
    //hardcoded string
        String input= "madam";
        boolean isPalindrome=true;

        //compare the string from both the ends
        for (int i=0; i<input.length() / 2; i++){
            if(input.charAt(i) != input.charAt(input.length() -1 -i )){
               isPalindrome= false;
                break;
            }
        }
        System.out.println("It is a Palindrome?:"+ isPalindrome);
    }
}

