class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum = 0;
        for(int ele: nums){
            totalSum += ele;
        }
        int minIdx = Integer.MAX_VALUE;
        long minDiff = Integer.MAX_VALUE;
        long avgDiff = 0;
        long leftSum = 0, rightSum = 0;
        for(int i = 0; i < nums.length; i++){
            leftSum += nums[i];
            rightSum = totalSum-leftSum;
            long rightAvg = 0;
            if(i != nums.length-1){
                rightAvg = rightSum/(nums.length - i - 1);
            }
            avgDiff = Math.abs(leftSum/(i+1) - rightAvg);
            if(minDiff > avgDiff){
                minDiff = avgDiff;
                minIdx = i;
            }
        }
        return minIdx;
    }
}