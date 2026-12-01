// sliding window(same as leetcode 567)
class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<Integer>();

        int[] pcnt = new int[26];
        for (char ch : p.toCharArray()) {
            pcnt[ch - 'a']++;
        }
        for (int i = 0; i <= s.length() - p.length(); i++) {
            int[] scnt = new int[26];
            for (int j = i; j < i + p.length(); j++) {
                scnt[s.charAt(j) - 'a']++;
            }
            if (Arrays.equals(pcnt, scnt)) {
                ans.add(i);
            }
        }
        return ans;
    }
}