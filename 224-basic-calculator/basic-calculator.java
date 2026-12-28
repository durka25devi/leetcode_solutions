class Solution {
    public int calculate(String s) {
        int sign=1;
        int num=0;
        int res=0;
        Stack<Integer> st=new Stack();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                num=num*10+(ch-'0');

            }
            else if(ch=='+'){
                res+=sign*num;
                sign=1;
                num=0;
            }
            else if(ch=='-'){
                res+=sign*num;
                sign=-1;
                num=0;
            }
            else if(ch=='('){
                st.push(res);
                st.push(sign);

                res=0;
                sign=1;
            }
            else if(ch==')'){
                res+=sign*num;
                num=0;
                res*=st.pop();
                res+=st.pop();
            }
        }
        res+=num*sign;
        return res;
        
    }
}