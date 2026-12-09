class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        if (ransomNote.length() > magazine.length()) {
            return false;
        }

        Map<Character, Integer> count = new HashMap<>();
        magazine.chars().forEach(c -> count.merge((char) c, 1, Integer::sum));
        for(char c:ransomNote.toCharArray()){
            if(count.getOrDefault(c,0)==0) return false;
            count.put(c,count.getOrDefault(c,0)-1);
        }
        return true;
    }
}