class Solution {
    int res = Integer.MAX_VALUE;
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        return dfs(dp,cost,n);
    }
    public int dfs(int[] dp,int[] cost,int n)
    {
        if(n < 0) return Integer.MAX_VALUE;
        if(n == 0 || n == 1)
        {
            return 0;
        }
        if(dp[n] == -1){
    
        int onestep = dfs(dp,cost,n-1) + cost[n-1];
        int twostep = dfs(dp,cost,n-2) + cost[n-2];
        dp[n]= Math.min(onestep,twostep);
        
        } 
        return dp[n];
    }
}
