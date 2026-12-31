class Solution {
    public boolean checkSubsequenceSum(int[] arr, int k) {
        // code here
        return subSeq(0,0,arr,k);

    }

    static boolean subSeq(int i , int sum , int[] arr, int k){
        if(sum == k){
            return true;
        }

        if(i==arr.length || sum>k){
            return false;
        }

        if(subSeq(i+1,sum+arr[i],arr,k)){
            return true;
        }
        return subSeq(i+1,sum,arr,k);
    }
}