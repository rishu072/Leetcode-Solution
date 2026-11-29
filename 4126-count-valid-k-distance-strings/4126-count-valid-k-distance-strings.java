class Solution {
    public int countValidStrings(int n, int k) {
        int num[] = {n,k};

        long mod = 1000000007;

        long ans = 1;

        for(int i = 0; i<num[1]; i++){
            ans = (ans * 26) % mod;
        }
        for(int i = num[1]; i<num[0]; i++){
            ans = (ans * 25) % mod;
        }
        return (int) ans;
    }
}