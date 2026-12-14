class LongestCommonPrefix {

    public static String findCommonPrefix(String[] str) {

        if (str == null || str.length == 0) {
            return "";
        }

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str[0].length(); i++) {
            char current = str[0].charAt(i);

            for (int j = 1; j < str.length; j++) {
                if (i>=str[j].length()||str[j].charAt(i) != current) {
                    return result.toString();
                }
            }
            result.append(current);

        }

        return result.toString();
    }

    public static void main(String[] args) {
        String[] strs = { "Alam", "Alnm", "Alma" };
        String result = findCommonPrefix(strs);
        System.out.println(result);
    }
}