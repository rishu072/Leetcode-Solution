class Solution {
    public int secondHighest(String s) {
        
        int freq[] = new int[10];

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= '0' && ch <= '9') {
                freq[ch - '0']++;
            }
        }

        int count = 0;

        for (int i = 9; i >= 0; i--) {
            if (freq[i] > 0) {
                count++;

                if (count == 2) {
                    return i;
                }
            }
        }
        return -1;
    }
}