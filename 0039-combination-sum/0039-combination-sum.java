class Solution {

    public void help(int nums[], int i, List<List<Integer>> ans,List<Integer> sub, int t){
        if(t == 0){
            ans.add(new ArrayList<>(sub));
            return;
        }
        if(t < 0 || i > nums.length - 1){
            return;
        }
        sub.add(nums[i]);
        help(nums,i,ans,sub,t - nums[i]);
        sub.remove(sub.size() - 1);
        help(nums, i + 1, ans, sub, t);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> sub = new ArrayList<>();

        help(candidates, 0, ans, sub, target);
        return ans;
    }
}