class Solution {
    public static final long M = 1000000007L;
    public int countValidStrings(int n, int k) {
        long firstK = func(26 , k);
        long K_to_n = func(25 , n - k);
        return (int) ((firstK * K_to_n) % M);
    }
    public static long func(long base , long exp){
        long res = 1;
        base = base % M;
        while(exp > 0){
            if(exp % 2 == 1){
                res = (res * base) % M;
            }
            base = (base*base) % M;
            exp /= 2;
        }
        return res;
    }
}