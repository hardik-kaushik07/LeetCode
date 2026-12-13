class Solution {
    public String replaceDigits(String s) {
        StringBuilder st = new StringBuilder();
        for(int i = 0; i < s.length(); i++){
            if(i % 2 == 0){
                st.append(s.charAt(i));
            }
            else{
                int ele = s.charAt(i) - '0';
                char ch = (char)(s.charAt(i-1) + ele);
                st.append(ch);
            }
        }
        return st.toString();
    }
}