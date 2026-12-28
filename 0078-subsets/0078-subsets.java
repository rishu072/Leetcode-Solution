class Solution {
    public void findsub(int i, int[] nums, List<Integer> ans, List<List<Integer>> result) {
        if (i == nums.length) {
            result.add(new ArrayList<>(ans));
            return;
        }

        ans.add(nums[i]);
        findsub(i + 1, nums, ans, result); // Yes

        ans.remove(ans.size() - 1);
        findsub(i + 1, nums, ans, result); // No
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        
        findsub(0, nums, new ArrayList<>(), result);
        return result;
    }
}