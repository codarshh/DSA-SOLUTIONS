class Solution {
    public ArrayList<ArrayList<Integer>> targetSumComb(int[] arr, int target) {
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        ArrayList<Integer> cur = new ArrayList<>();
        bt(0, arr, target, cur, res);
        return res;
    }

    private void bt(int idx, int[] arr, int target, ArrayList<Integer> cur, ArrayList<ArrayList<Integer>> res) {
        if (target == 0) {
            res.add(new ArrayList<>(cur));
            return;
        }
        if (idx == arr.length) {
            return;
        }

        if (arr[idx] <= target) {
            cur.add(arr[idx]);
            bt(idx, arr, target - arr[idx], cur, res);
            cur.remove(cur.size() - 1);
        }

        bt(idx + 1, arr, target, cur, res);
    }
}