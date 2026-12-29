class Solution {
    public void helper(int[] nums, List<List<Integer>> ans, List<Integer> sub, int i) {
        if(i == nums.length) {
            ans.add(new ArrayList<>(sub));
            return;
        }

        sub.add(nums[i]);
        helper(nums, ans, sub, i + 1);
        sub.remove(sub.size() - 1);

        while(i < nums.length - 1 && nums[i] == nums[i + 1]) {
            i++;
        }

        helper(nums, ans, sub, i + 1);
    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> sub = new ArrayList<>();

        Arrays.sort(nums);

        helper(nums, ans, sub, 0);
        return ans;
    }
}