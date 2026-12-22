class Solution {
    static int nthEvenFibonacci(int n) {
        if (n == 1) return 2;
        if (n == 2) return 8;

        return 4 * nthEvenFibonacci(n - 1) + nthEvenFibonacci(n - 2);
    }
}