class Solution {
    public int firstMatchingIndex(String s) {
        int i = 0, n = s.length();
        while(i<n){
            if(s.charAt(i) == s.charAt(n-i-1)){
                return i;
            }
            else{
                i++;
            }
        }
        return -1;
    }
}