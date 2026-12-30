class Solution {
    public void help(int idx, int k, int n, List<List<Integer>> ans, List<Integer> curr){
        if(curr.size() == k && n == 0){
            if(n == 0){
                ans.add(new ArrayList<>(curr));
            }
            return;
        }
        for(int i = idx; i<=9; i++){
            curr.add(i);
            help(i + 1, k, n - i, ans, curr);
            curr.remove(curr.size() - 1);
        }
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        help(1,k,n,ans,curr);
        return ans;
    }
}