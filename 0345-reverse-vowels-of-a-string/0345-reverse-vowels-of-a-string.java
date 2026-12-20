class Solution {
    public String reverseVowels(String s) {
        if (s.trim().isEmpty() || s.length() < 2) return s;
        Set<Character> set = Set.of('a','A','e','E','i','I','o','O','u','U');
        StringBuilder sb = new StringBuilder(s);
        int p1 = 0, p2 = s.length() - 1;
        while (p1 <= p2) {
            //  * 
            //leetcode
            //     *
            while(p1 < p2 && !set.contains(sb.charAt(p1))) p1++;
            while(p1 < p2 && !set.contains(sb.charAt(p2))) p2--;
            char cur = sb.charAt(p1);
            sb.setCharAt(p1, sb.charAt(p2)); 
            sb.setCharAt(p2, cur);
            p1++; p2--;
        }
        return sb.toString();
    }
}