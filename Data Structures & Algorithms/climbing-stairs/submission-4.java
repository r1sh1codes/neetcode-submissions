class Solution {
    int res=  0;
    int[] ways;
    public int climbStairs(int n) {
        //brute each step = two possibilities
        //1 or 2 steps
       ways = new int[n+1];
        Arrays.fill(ways,-1);
        // return dfs(ways,n);
        dfs(n);
        return ways[n];
        //only 1 variable is changing (1d table)
    
    }
    public int dfs(int target)
    {
        if(target < 0) return 0;
        if(target == 0) return 1;
        if(ways[target] == -1)
        {
      int onestep = dfs(target-1);
      int twostep = dfs(target -2);
      ways[target]= onestep + twostep;
     
      }
       return ways[target];
    }
}
