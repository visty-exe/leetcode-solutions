class Solution {
    public String countAndSay(int n) {
        String s = "1";
        for (int i = 0; i < n - 1; i++) {
            int j = 0;
            StringBuilder sb = new StringBuilder();
            while (j < s.length()) {
                int count = 0;
                char ch = s.charAt(j);

                while (j < s.length() && s.charAt(j) == ch) {
                    j++;
                    count++;
                }
                sb.append(count).append(ch);
            }
            s = sb.toString();
        }
        return s;
    }
}