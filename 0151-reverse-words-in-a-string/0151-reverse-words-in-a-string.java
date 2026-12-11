
class Solution {
    public String reverseWords(String s) {
        StringBuilder ans = new StringBuilder();
        StringBuilder sb = new StringBuilder();
        for (int i = s.length() - 1; i >= 0; i--) {
            char ch = s.charAt(i);
            if (ch != ' ') {
                sb.append(ch);
            }
            else {
                if (sb.length() > 0) {
                    sb.reverse();
                    if (ans.length() > 0) {
                        ans.append(" ");
                    }
                    ans.append(sb);
                    sb.setLength(0);
                }
            }
        }
        if (sb.length() > 0) {
            sb.reverse();
            if (ans.length() > 0) {
                ans.append(" ");
            }
            ans.append(sb);
        }
        return ans.toString();
    }
}
