class Solution {
    public boolean isPalindrome(String s) {
        if (s.trim().isEmpty() || s.length() < 2) return true;
        int p1 = 0, p2 = s.length() -1;
        s = s.toLowerCase();
        while(p1 <= p2) {
            while(p1 < p2 && !Character.isLetterOrDigit(s.charAt(p1))) p1++;
            while(p1 < p2 && !Character.isLetterOrDigit(s.charAt(p2))) p2--;                       
            if (s.charAt(p1) != s.charAt(p2)) return false;
            p1++; p2--;
        }
        return true;
    }
}