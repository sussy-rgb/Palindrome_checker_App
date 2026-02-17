public class Palindrome_checker_AppUC4 {

    public static void main(String[] args) {
        String originalString = "madam";
        char[] chars = originalString.toCharArray();
        boolean isPalindrome = true;

        int start = 0;
        int end = chars.length - 1;

        while (start < end) {
            if (chars[start] != chars[end]) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        if (isPalindrome) {
            System.out.println("\"" + originalString + "\" is a palindrome.");
        } else {
            System.out.println("\"" + originalString + "\" is NOT a palindrome.");
        }
    }
}

