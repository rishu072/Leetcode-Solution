class Solution {
    public void helper(String s, int i, String curr, List<String> ans){
        if(i == s.length()){
            ans.add(curr);
            return;
        }
        if(Character.isLetter(s.charAt(i))){
            helper(s, i + 1, curr + Character.toLowerCase(s.charAt(i)), ans);
            helper(s, i + 1, curr + Character.toUpperCase(s.charAt(i)), ans);
        }else{
            helper(s,i + 1, curr + s.charAt(i), ans);
        }
    }

    public List<String> letterCasePermutation(String s) {
        List<String> ans = new ArrayList<>();
        helper(s,0,"",ans);
        return ans;
    }
}