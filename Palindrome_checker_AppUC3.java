public class Palindrome_checker_AppUC3 {

    public static void main(String[] args) {
        String originalString = "level"; // Hardcoded string to check
        String reversedString = "";

        // Build the reversed string
        for (int i = originalString.length() - 1; i >= 0; i--) {
            reversedString += originalString.charAt(i);
        }

        // Compare original and reversed
        if (originalString.equals(reversedString)) {
            System.out.println("\"" + originalString + "\" is a palindrome.");
        } else {
            System.out.println("\"" + originalString + "\" is NOT a palindrome.");
        }
    }
}
