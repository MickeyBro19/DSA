class Solution {
    public int firstUniqChar(String s) {
        int ans = Integer.MAX_VALUE;
        for (char c = 'a'; c <= 'z'; c++) {
            int first = s.indexOf(c);
            if (first != -1 && first == s.lastIndexOf(c))
                ans = Math.min(ans, first);
        }
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}