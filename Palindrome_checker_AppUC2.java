public class Palindrome_checker_AppUC2 {

    public static void main(String[] args) {
        String testString = "radar"; // Hardcoded string to check
        boolean isPalindrome = true;

        int length = testString.length();
        for (int i = 0; i < length / 2; i++) {
            if (testString.charAt(i) != testString.charAt(length - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome) {
            System.out.println("\"" + testString + "\" is a palindrome.");
        } else {
            System.out.println("\"" + testString + "\" is NOT a palindrome.");
        }
    }
}
