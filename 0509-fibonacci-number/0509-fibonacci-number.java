class Solution {
    public int fib(int n) {
        int[] dp=new int[n+1];
        Arrays.fill(dp,0);
        return helper(n,dp);
    }
    public int helper(int n,int[] dp){
        if(n==0||n==1) return n;
        int a=0,b=0;
        if(dp[n-1]!=0){
            a=dp[n-1];
        }
        else{
            a=helper(n-1,dp);
            dp[n-1]=a;
        }
        if(dp[n-2]!=0){
            b=dp[n-2];
        }
        else{
            b=helper(n-2,dp);
            dp[n-2]=b;
        }
        return a+b;
    }
}