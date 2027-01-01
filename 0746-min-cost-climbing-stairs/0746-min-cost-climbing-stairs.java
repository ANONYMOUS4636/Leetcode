class Solution {
    int[] dp;
    public int minCostClimbingStairs(int[] cost) {
        dp=new int[cost.length];
        Arrays.fill(dp,-1);
        return Math.min(min(0,cost),min(1,cost));
    }
    public int min(int i,int[] cost) {
        if(i>=cost.length) return 0;
        if(dp[i]!=-1) return dp[i];
        int a=cost[i]+min(i+1,cost);
        int b=cost[i]+min(i+2,cost);
        int ans=Math.min(a,b);
        dp[i]=Math.min(a,b);
        return ans;
    }
}