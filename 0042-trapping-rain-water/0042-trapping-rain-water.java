class Solution {
    public int trap(int[] height) {
        int totalWaterTrap = 0;
        int[] dp1 = new int[height.length];
        int[] dp2 = new int[height.length];
        Arrays.fill(dp1, -1); Arrays.fill(dp2, -1);
        for(int i = 0; i < height.length; i++){
            int left = solveForLeft(i, height, dp1);
            int right = solveForRight(i, height, dp2);
            totalWaterTrap += Math.min(left, right) - height[i];
        }
        return totalWaterTrap;
    }
    public int solveForLeft(int i, int[] height, int[] dp){
        if(i == 0) return dp[i] = height[i];
        if(dp[i] != -1) return dp[i];
        return dp[i] = Math.max(height[i], solveForLeft(i-1, height, dp));
    }

    public int solveForRight(int i, int[] height, int[] dp){
        if(i == height.length-1) return dp[i] = height[i];
        if(dp[i] != -1) return dp[i];
        return dp[i] = Math.max(height[i], solveForRight(i+1, height, dp));
    }
}