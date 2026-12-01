class Solution {
    public List<List<Integer>> findSubsequences(int[] nums) {
        HashSet<List<Integer>> set = new HashSet<>();
        boolean[] vis = new boolean[nums.length]; 
        solve(nums, 0, set, new ArrayList<>(), vis, Integer.MIN_VALUE);
       List<List<Integer>> ans = new ArrayList<>(set);
       return ans;
    }

    void solve(int[] nums, int idx, HashSet<List<Integer>> set, List<Integer> list, boolean[] vis, int prev){
        if(list.size()>=2){
        set.add(new ArrayList<>(list));
        }
        for(int i = idx; i < nums.length; i++){
            if(nums[i] < prev) continue;
                vis[i] = true;
                list.add(nums[i]);
                solve(nums, i+1, set, list, vis, nums[i]);
                list.remove(list.size()-1);
                vis[i] = false;
            
        }
    }
}