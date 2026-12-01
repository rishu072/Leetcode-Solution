class Solution {
    public int titleToNumber(String cT) {
        int res = 0;
        for(int i = 0; i<cT.length(); i++){
            res = res * 26 + (cT.charAt(i) - 'A' + 1);
        }
        return res;
    }
}