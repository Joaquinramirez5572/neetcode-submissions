class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> f1 = new HashMap<>();
        HashMap<Character, Integer> f2 = new HashMap<>();

        if (s.length() != t.length()) {
            return false;
        }

        for (int i = 0; i < s.length(); i++) {
            f1.merge(s.charAt(i), 1, Integer::sum);
        }
        for (int i = 0; i < t.length(); i++) {
            f2.merge(t.charAt(i), 1, Integer::sum);
        }

        if (!(f1.equals(f2))) {
            return false;
        }
        return true;
    }    
}
