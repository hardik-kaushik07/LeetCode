class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int[] nums = arr.clone();
        Arrays.sort(nums);
        Map<Integer, Integer> map = new HashMap<>();
        int currRank = 1;
        for(int i = 0; i < nums.length; i++){
            if(map.containsKey(nums[i])) continue;
            map.put(nums[i], currRank);
            currRank++;
        }
        for(int i = 0; i < nums.length; i++){
            arr[i] = map.get(arr[i]);
        }
        return arr;
    }
}