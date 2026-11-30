class Solution {
    public int numTilePossibilities(String tiles) {
        Set<String> set = new HashSet<>();
        boolean[] vis = new boolean[tiles.length()];
        solve(tiles, set, new StringBuilder(), vis);
        return set.size()-1;
    }
    void solve(String tiles, Set<String> set, StringBuilder s, boolean[] vis){
        set.add(s.toString());
        for(int i = 0; i < tiles.length(); i++){
            if(!vis[i]){
                vis[i] = true;
                solve(tiles, set, s.append(tiles.charAt(i)), vis);
                vis[i] = false;
                s.deleteCharAt(s.length() - 1);
            }
        }
    }
}