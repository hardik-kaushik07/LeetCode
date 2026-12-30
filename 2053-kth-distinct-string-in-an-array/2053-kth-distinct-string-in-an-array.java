class Solution {
    public String kthDistinct(String[] arr, int k) {
        List<String> list = new ArrayList<>();
        Map<String, Integer> map = new HashMap<>();
        for(String ch : arr){
            map.put(ch, map.getOrDefault(ch,0)+1);
        }
        for(String ch : arr){
            if(map.get(ch)==1){
                list.add(ch);
            }
        }
        if(list.size() < k){
            return "";
        }

        return list.get(k - 1);

        
    }
}