/**
 * ValidAnagram
 */
public class ValidAnagram {

    public static boolean isAnagram(String s1, String s2) {

        if (s1.length() != s2.length()) {
            return false;
        }
        char[] t = s2.toCharArray();
        boolean used[] = new boolean[t.length];

        for (int i = 0; i < s1.length(); i++) {

            boolean isFound = false;

            for (int j = 0; j < t.length; j++) {

                if (!used[j] && s1.charAt(i) == t[j]) {
                    used[j] = true;
                    isFound = true;
                    break;
                }
            }
            if (!isFound) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String str1 = "alam";
        String str2 = "mala";
        boolean isValid = isAnagram(str1, str2);
        System.out.println(isValid);
    }

}