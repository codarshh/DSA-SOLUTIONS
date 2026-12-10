class Solution {
    public int[] countBits(int n) {
        int[] ans = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            ans[i] = count(i);
        }
        return ans;
    }
    int count(int n) {
      if (n == 0) return 0;
      int ans = (n & 1) + count(n >> 1);
        return ans;
    }
}