class Solution {
    public String resultingString(String s) {
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ans.length() > 0 &&
                (Math.abs(ans.charAt(ans.length() - 1) - ch) == 1 ||
                 Math.abs(ans.charAt(ans.length() - 1) - ch) == 25)) {

                ans.deleteCharAt(ans.length() - 1);

            } else {
                ans.append(ch);
            }
        }

        return ans.toString();
    }
}