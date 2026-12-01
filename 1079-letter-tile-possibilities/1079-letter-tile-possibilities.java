class Solution {
    // public int numTilePossibilities(String tiles) {
    //     Set<String> set = new HashSet<>();
    //     boolean[] vis = new boolean[tiles.length()];
    //     solve(tiles, set, new StringBuilder(), vis);
    //     return set.size()-1;
    // }
    // void solve(String tiles, Set<String> set, StringBuilder s, boolean[] vis){
    //     set.add(s.toString());
    //     for(int i = 0; i < tiles.length(); i++){
    //         if(!vis[i]){
    //             vis[i] = true;
    //             solve(tiles, set, s.append(tiles.charAt(i)), vis);
    //             vis[i] = false;
    //             s.deleteCharAt(s.length() - 1);
    //         }
    //     }


    // int  count  = 0;
    public int numTilePossibilities(String tiles) {
        char[] arr = tiles.toCharArray();
        Arrays.sort(arr);
        boolean[] vis = new boolean[tiles.length()];
        
        return solve(arr, vis);
    }
    int solve(char[] arr, boolean[] vis){
        int count = 0;
        for(int i = 0; i < arr.length; i++){
            if(vis[i]) continue;
            if(i>0 && arr[i] == arr[i-1] && !vis[i-1]) continue;
            vis[i] = true;
            count++;
            count += solve(arr, vis);
            vis[i] = false;
        }
        return count;
    }
}