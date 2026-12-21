class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int ans = 0;

        for (int i = 0; i < chars.length(); i++) {
            int count = 0;

            for (int j = 0; j < word.length(); j++) {
                if (word.charAt(j) == chars.charAt(i)) {
                    count++;
                }
            }

            ans += Math.min(count, limits[i]);
        }

        return ans;
    }
}