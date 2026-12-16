class Solution {
    public int longestSubarray(int[] nums) {
        
        int n = nums.length;
        int plain = 1, older = 0;
        int keep = 1, ans = 1;

        for (int i = 1; i < n; i++) {
            int newKeep = 2;

            if (nums[i - 1] <= nums[i]) {
                newKeep = Math.max(newKeep, keep + 1);
            }

            if (i >= 2 && nums[i - 2] <= nums[i]) {
                newKeep = Math.max(newKeep, older + 2);
            }

            ans = Math.max(ans, Math.max(newKeep, plain + 1));

            older = plain;

            if (nums[i - 1] <= nums[i]) {
                plain++;
            } else {
                plain = 1;
            }

            keep = newKeep;
        }

        return ans;
    }
}