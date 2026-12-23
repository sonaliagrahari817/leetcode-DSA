class Solution {
    public String minWindow(String s, String t) {

        if (s.length() < t.length()) {
            return "";
        }
        int[] freq = new int[128];
        for (int i = 0; i < t.length(); i++) {
            freq[t.charAt(i)]++;
        }
        int j = 0;
        int count = t.length();
        int min = Integer.MAX_VALUE;
        int start = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (freq[ch] > 0) {
                count--;
            }
            freq[ch]--;
            while (count == 0) {
                int len = i - j + 1;
                if (len < min) {
                    min = len;
                    start = j;
                }
                char old = s.charAt(j);
                freq[old]++;
                if (freq[old] > 0) {
                    count++;
                }
                j++;
            }
        }
        if (min == Integer.MAX_VALUE) {
            return "";
        }
        return s.substring(start, start + min);
    }
}