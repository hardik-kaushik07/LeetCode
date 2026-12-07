class Solution {
    public int minimumBuckets(String hamsters) {
        char[] chr = hamsters.toCharArray();
        int ans = 0;
        for(int i = 0; i < chr.length; i++){
            if(chr[i]!='H') continue;
            if(i > 0 && chr[i-1]=='F') continue;
            if(i+1 < chr.length && chr[i+1]=='.'){
                chr[i+1] = 'F';
                ans++;
            }
            else if(i > 0 && chr[i-1]=='.'){
                chr[i-1] = 'F';
                ans++;
            }
            else return -1;
        }
        return ans;
    }
}