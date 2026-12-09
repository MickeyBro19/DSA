class Solution {
    public int longestPalindrome(String s) {
        Map<Character, Integer> count = new HashMap<>();
        s.chars().forEach(c -> count.merge((char) c, 1, Integer::sum));

        int length = 0;
        boolean hasOdd = false;

        for (int freq : count.values()) {
            if (freq % 2 == 0) {
                length += freq;
            } else {
                length += freq - 1;
                hasOdd = true;
            }
        }

        return hasOdd ? length + 1 : length;
    }
}