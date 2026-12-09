class Solution {
    public int maxNumberOfBalloons(String text) {
        char[] ch=text.toCharArray();
        Map<Character,Integer> count=new HashMap<>();
        text.chars().forEach(c->count.merge((char) c,1,Integer::sum));
        int b=count.getOrDefault('b',0);
        int a=count.getOrDefault('a',0);
        int l=count.getOrDefault('l',0)/2;
        int o=count.getOrDefault('o',0)/2;
        int n=count.getOrDefault('n',0);
        
        return Math.min(b, Math.min(a, Math.min(l, Math.min(o, n))));
    }
}