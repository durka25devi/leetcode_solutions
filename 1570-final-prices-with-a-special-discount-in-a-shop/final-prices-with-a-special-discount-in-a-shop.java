class Solution {
    public int[] finalPrices(int[] prices) {
        int ans[]=new int[prices.length];
        Stack<Integer>st=new Stack();
        int n=prices.length;
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && st.peek()>prices[i]){
                st.pop();
            }
            ans[i]=prices[i];
            if(!st.isEmpty()){
                ans[i]=prices[i] - st.peek();
            }
            st.push(prices[i]);
        }

        return ans;
        
    }
}