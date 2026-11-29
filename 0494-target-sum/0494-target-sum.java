class Solution {
// Normal Recursion:

    // public int findTargetSumWays(int[] nums, int target) {
    //     return solve(nums, target, 0);
    // }
    // public int solve(int[] nums, int target, int i){

        

    //     if(i == nums.length) {
    //         if(target == 0) return 1;
    //         return 0;
    //     }
    //     // Either we take '-' or we take '+'.

    //     // Take means we are taking '+' and now we substract from target.
    //     // like target-(+num[i]) this way.
    //     int take = solve(nums, target-nums[i], i+1);

    //     // Now in skip we take  '-' so we add into target as target-(-nums[i]) this way.
    //     int skip = solve(nums, target+nums[i], i+1);

    //     return take+skip;
    // }


    // Using Resursion + Memoization:

    public int findTargetSumWays(int[] nums, int target) {
        int sum = 0;
        for(int ele: nums){
            sum += ele;
        }
        int[][] dp = new int[nums.length][2*sum+1];

        // Why we are making dp of column size 2*sum  it is because if we get negative in the addition of nums[i] in the solve function we do not return as we take it  so for nums[i+1] we can add to get our target.  So thats why the sum is 5 for example 1, so we can not make column of negative  length, and in the solve function we an get +5 to -5, so we make column of length 2*sum +1 so now it becommes 2*5 = 10 + 1 = 11.

        for(int i = 0; i < dp.length; i++){
            for(int j = 0; j < dp[0].length; j++){
                dp[i][j] = -1;
            }
        }
        return solve(nums, target, 0, dp, 0, sum);
    }
    public int solve(int[] nums, int target, int i, int[][] dp, int res, int sum){

        if(i == nums.length) {
            if(res == target) return 1;
            return 0;
        }

        if(dp[i][res+sum] != -1) return dp[i][res+sum];
        // Either we take '-' or we take '+'.

        // Take means we are taking '+' and now we substract from target.
        // like target-(+num[i]) this way.
        int take = solve(nums, target, i+1, dp, res-nums[i], sum);

        // Now in skip we take  '-' so we add into target as target-(-nums[i]) this way.
        int skip = solve(nums, target, i+1, dp, res+nums[i], sum);

        return dp[i][res+sum] = take+skip;
    }
}