class Solution {
    public long maxScore(int[] nums, int x) {
        long[][] dp = new long[nums.length][2];
        for(int i = 0; i < dp.length; i++){
            for(int j = 0; j < 2; j++){
                dp[i][j] = -1;
            }
        }
        return solve(nums, x, nums[0]%2, 0, dp);
    }
    public long solve(int[] nums, int x, int count, int i, long[][] dp){
        if(i == nums.length) return 0;
        if(dp[i][count] != -1) return dp[i][count];
        long skip = solve(nums, x, count, i+1, dp);
        long take = nums[i] + solve(nums, x, nums[i]%2, i+1, dp);
        if(nums[i]%2 != count){
            take  -= x;
        }
        return dp[i][count] = Math.max(skip, take);
    }
}