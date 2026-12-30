class Solution {
    public List<String> powerSet(String s) {
        // Code here
        List<String> ans = new ArrayList<>();
        solve(0,"",s,ans);
        Collections.sort(ans);
        return ans;
    }
    public void solve(int i , String curr,String s , List<String> ans){
        if(i==s.length()){
            ans.add(curr);
            return;
        }
        solve(i+1, curr + s.charAt(i), s, ans);
        solve(i+1,curr,s,ans);
    }
}