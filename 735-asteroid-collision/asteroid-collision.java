class Solution {
    public int[] asteroidCollision(int[] ast) {
        Stack<Integer> st=new Stack();
        for(int i=0;i<ast.length;i++){
            boolean alive=true;
            int curr=ast[i];
            while(!st.isEmpty() && st.peek()>0 && alive && curr<0){
                if(st.peek()<-curr){
                    st.pop();
                }
                else if(st.peek()==-curr){
                    st.pop();
                    alive=false;
                }
                else{
                    alive=false;
                }

            }
            if(alive){
                st.push(curr);
            }
        }
        int size=st.size();
        int ans[]=new int[size];
        
        while(!st.isEmpty()){
            ans[--size]=st.pop();

        }

        return ans;
    }
}