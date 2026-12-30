class Solution {
    public void help(int[] nums, int idx, int target,List<List<Integer>> ans, List<Integer> sub) {
        if(target == 0) {
            ans.add(new ArrayList<>(sub));
            return;
        }
        for(int i = idx; i < nums.length; i++) {
            if(i > idx && nums[i] == nums[i - 1]) {
                continue;
            }
            if(nums[i] > target) {
                break;
            }
            sub.add(nums[i]);
            help(nums, i + 1, target - nums[i], ans, sub);
            sub.remove(sub.size() - 1);
        }
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> sub = new ArrayList<>();

        help(candidates, 0, target, ans, sub);
        return ans;
    }
}
