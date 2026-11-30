class Solution {
    int res = -1;
    int[] dp;
    public int rob(int[] nums) {
       
    
        dp = new int[nums.length+1];
         Arrays.fill(dp,-1);
        dfs(nums,0);
        for(int x:dp)
        res = Math.max(res,x);
        return res;
    }
    public int dfs(int[] nums,int idx)
    {
        if(idx >= nums.length)
        {
            // System.out.println(s);
            // res = Math.max(res,s);
            return 0;
        }
        
        if(dp[idx] == -1)
        {
            int take = nums[idx] + dfs(nums,idx+2);
            int nottake = dfs(nums,idx+1);
            dp[idx] = Math.max(take,nottake);
        }
        return dp[idx];
    }
}
