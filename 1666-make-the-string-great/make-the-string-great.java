class Solution {
    public String makeGood(String s) {
        Stack<Character> st=new Stack();
        for(int i=0;i<s.length();i++){
            if(!st.isEmpty()){
                char pre=st.peek();
                if((pre >= 'a' && pre <= 'z' && s.charAt(i) >= 'A' && s.charAt(i) <= 'Z' && pre - s.charAt(i) == 32) ||
                   (pre >= 'A' && pre <= 'Z' && s.charAt(i) >= 'a' && s.charAt(i) <= 'z' && s.charAt(i) - pre == 32)) {
                    st.pop();
                }
                else{
                st.push(s.charAt(i));
                }
            }
        else{
            st.push(s.charAt(i));
        }
    }
        StringBuilder ss=new StringBuilder();

        while(!st.isEmpty()){
            ss.append(st.pop());

        }
        return ss.reverse().toString();
        
    }
}