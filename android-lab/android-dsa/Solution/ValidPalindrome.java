/**
 * ValidPalindrome
 */
public class ValidPalindrome {

    public static boolean isPalindrome(String str) {

        String cleanedString = str.toLowerCase().replaceAll("[^a-z0-9]", "");
        String reversed = "";

        for (int i = cleanedString.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }

        if (reversed.equals(cleanedString)) {
            return true;
        }
        System.out.println(reversed);

        return false;
    }

    public static void main(String[] args) {
        String str = "malayalam";
        boolean isValid = isPalindrome(str);
        System.out.println(isValid);
    }
}