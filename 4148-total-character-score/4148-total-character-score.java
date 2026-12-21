class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
      int[] remaining = new int[26];

        for (int i = 0; i < chars.length(); i++) {
            remaining[chars.charAt(i) - 'a'] = limits[i];
        }

        int ans = 0;

        for (char ch : word.toCharArray()) {
            int index = ch - 'a';

            if (remaining[index] > 0) {
                ans++;
                remaining[index]--;
            }
        }

        return ans;  
    }
}