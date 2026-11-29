class Solution {
    public int lengthOfLongestSubsequence(List<Integer> nums, int target) {
        int[][] dp = new int[nums.size()][target+1];
        for(int i = 0; i < dp.length; i++){
            for(int j = 0; j < dp[0].length; j++){
                // dp[i][j] = -1;
                dp[i][j] = -2;
            }
        }
        // int ans = solve(nums, target, dp, 0);
        // if(ans == Integer.MIN_VALUE) return -1;
        // return ans;
        return solve(nums, target, dp, 0);
    }
    
    public int solve(List<Integer> nums, int target, int[][] dp, int i){
        if(i == nums.size()){
            if(target == 0) return 0;
            // else return Integer.MIN_VALUE;
            else return -1;
        }
        // if(dp[i][target] != -1) return dp[i][target];
        if(dp[i][target] != -2) return dp[i][target];

        int skip = solve(nums, target, dp, i+1);
        if(target-nums.get(i) < 0) return skip;

        int take = solve(nums, target-nums.get(i), dp, i+1);
        // if(take != Integer.MIN_VALUE) take = take+1;
        if(take != -1) take = take+1;

        return dp[i][target] = Math.max(take, skip);
    }
}