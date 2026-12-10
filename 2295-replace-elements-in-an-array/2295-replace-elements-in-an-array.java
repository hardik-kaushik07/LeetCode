class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], i);
        }
        for(int[] arr : operations){
            int i = map.get(arr[0]);
            nums[i] = arr[1];
            // map.remove(arr[0]);
            map.put(arr[1], i);
        }
        return nums;
    }
}