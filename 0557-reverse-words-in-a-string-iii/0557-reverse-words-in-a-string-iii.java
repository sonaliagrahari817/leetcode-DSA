
class Solution {
    public String reverseWords(String s) {
        String ans = "";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch != ' ') {
                sb.append(ch);
            }
            else {
                if (sb.length() > 0) {
                    sb.reverse();
                    if (ans.length() > 0) {
                        ans += " ";
                    }
                    ans += sb;
                    sb = new StringBuilder();
                }
            }
        }
        if (sb.length() > 0) {
            sb.reverse();
            if (ans.length() > 0) {
                ans += " ";
            }
            ans += sb;
        }
        return ans;
    }
}