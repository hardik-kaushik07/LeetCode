class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = 0;
        for(int i = 0; i < nums.length; i++){
            sum += nums[i];
        }

        if(sum%k != 0) return false;
        boolean[] vis = new boolean[nums.length];
        Arrays.sort(nums);
        return solve(nums, sum/k, 0, k, vis, sum/k);
    }
    // boolean solve(int[] nums, int target, int idx, int k, boolean[] vis, int originalTarget){
    //     if(k == 1) return true;
    //     if(idx==nums.length){return false;}
    //     if(target==0){
    //         return solve(nums, originalTarget, 0, k-1, vis, originalTarget);
    //     }

    //     boolean skip = solve(nums, target, idx+1, k, vis, originalTarget);
    //     if(skip) return true;
    //    if(!vis[idx]){
    //     if(target-nums[idx]<0) return false;
    //     vis[idx] = true;
    //     boolean take = solve(nums, target-nums[idx], idx+1, k, vis, originalTarget);
    //     if(take) return true;
    //     vis[idx] = false;
    //    }
    //    return  false;
    // }

    boolean solve(int[] nums, int target, int idx, int k, boolean[] vis, int originalTarget){
        if(k == 1) return true;
        if(target==0){
            return solve(nums, originalTarget, 0, k-1, vis, originalTarget);
        }
        if(idx==nums.length){return false;}
        for(int i = idx; i < nums.length; i++){
            if(vis[i]) continue;
            if(target-nums[i] < 0) break;
            vis[i] = true;
            if(solve(nums, target-nums[i],  i+1 , k, vis, originalTarget)) return true;
            vis[i] = false;
        }
        return false;
    }
}