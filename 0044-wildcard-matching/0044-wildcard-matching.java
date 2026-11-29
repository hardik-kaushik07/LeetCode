class Solution {

    // Normal Recursion:
    // public boolean isMatch(String s, String p) {
    //     return solve(0, 0, s, p);
    // }
    // public boolean solve(int i, int j, String s, String p){
    //     if(i == s.length() && j == p.length()) return true;
    //     if(j == p.length()) return false;
    //     if(i== s.length()){
    //         for(int k = 0; k <= j; k++){
    //             if(p.charAt(k) == '*') return true;
    //         }
    //         return false;
    //     }

    //     if(s.charAt(i) == p.charAt(j) || p.charAt(j) == '?'){
    //         return solve(i+1, j+1, s, p);
    //     }

    //     if(p.charAt(j) == '*'){

    //         // We can either move j forward as we skip it.
    //         boolean skip = solve(i, j+1, s, p);

    //         // if we take it, then we i forward not j, as new i can be match or skip.
    //         boolean take = solve(i+1, j, s, p);

    //         return skip || take;
    //     }
    //     return false;
    // }

    // Using Memoization:

    public boolean isMatch(String s, String p) {
        int[][] dp = new int[s.length()][p.length()];
        for(int i = 0; i < dp.length; i++){
            for(int j = 0; j < dp[0].length; j++){
                dp[i][j] = -1;  
            }
        }
        return solve(0, 0, s, p, dp);
    }
    public boolean solve(int i, int j, String s, String p, int[][] dp){
        if(i == s.length() && j == p.length()) return true;
        if(j == p.length()) return false;
        if(i== s.length()){
            for(int k = j; k < p.length(); k++){
                if(p.charAt(k) != '*') return false;
            }
            return true;
        }

        if(s.charAt(i) == p.charAt(j) || p.charAt(j) == '?'){
            if(solve(i+1, j+1, s, p, dp)) dp[i][j] = 1;
            else dp[i][j] = 0;

            if(dp[i][j] == 1) return true;
            else return false;
        }
        if(dp[i][j] != -1) {
            if(dp[i][j] == 1) return true;
            return false;
        }
        if(p.charAt(j) == '*'){

            // We can either move j forward as we skip it.
            boolean skip = solve(i, j+1, s, p, dp);

            // if we take it, then we i forward not j, as new i can be match or skip.
            boolean take = solve(i+1, j, s, p, dp);

            if(skip || take) dp[i][j] = 1;
            else dp[i][j] = 0;

            if(dp[i][j] == 1) return true;
            else return false;
        }
        dp[i][j] = 0;
        return false;
    }
}