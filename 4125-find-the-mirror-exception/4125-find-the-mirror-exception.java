class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int val : nums){
            set.add(val);
        }
        for(int i = 0; i < nums.length; i++){
            int x = nums[i];
            int reverseDigit = 0;
            while(x > 0){
                int digit = x % 10;
                reverseDigit = reverseDigit*10  + digit;
                x = x/10;
            }
            if(!set.contains(reverseDigit)){
                return nums[i];
            }
        }
        return -1;
    }
}