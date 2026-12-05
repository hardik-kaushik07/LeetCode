class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        st.push(s.charAt(0));
        StringBuilder str = new StringBuilder();
        for(int i = 1; i < s.length(); i++){
            if(!st.isEmpty() && s.charAt(i) - st.peek() == 1){
                st.pop();
                continue;
            }
            else if(!st.isEmpty() && st.peek() - s.charAt(i) == 1){
                st.pop();
                continue;
            }
            else if(!st.isEmpty() && (st.peek() - s.charAt(i) == 25 || s.charAt(i) - st.peek() == 25)){
                st.pop();
                continue;
            }
            else{
                st.push(s.charAt(i));
            }
        }
        while(!st.isEmpty()){
            str.append(st.pop());
        }

        str.reverse();
        return str.toString();
    }
}