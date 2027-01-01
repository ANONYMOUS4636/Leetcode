class Solution {
    public int fib(int n) {
        int[] dp=new int[n+1];
        Arrays.fill(dp,0);
        return helper(n,dp);
    }
    public int helper(int n,int[] dp){
        if(n==0||n==1) return n;
        if(dp[n]!=0) return dp[n];
        int ans=helper(n-1,dp)+helper(n-2,dp);
        dp[n]=ans;
        return ans;
    }
}