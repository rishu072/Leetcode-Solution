class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        Arrays.sort(freq);

        int distinct = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] != 0) {
                distinct++;
            }
        }

        if (distinct <= k) {
            return 0;
        }

        int ans = 0;

        for (int i = 26 - distinct; i < 26; i++) {
            int d = freq[i];
            ans += d;
            distinct -= 1;
            if (distinct <= k) {
                return ans;
            }
        }

        return 0;
    }
}