class Solution {
    public boolean isAnagram(String s, String t) {
        int s1 = s.length();
        int s2 = t.length();

        int[] freq = new int[26];

        if(s1 != s2) {
            return false;
        }

        for(int i = 0; i < s.length(); i ++){
           freq[s.charAt(i) - 'a'] ++;
           freq[t.charAt(i) - 'a'] --; 
        }

        for(int f : freq) {
            if(f != 0) {
                return false;
            }
        }
        return true;



    }
}
