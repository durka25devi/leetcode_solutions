class Solution {
    public long subArrayRanges(int[] arr) {
//subarray minimum
        Stack<Integer>st=new Stack();
        int n=arr.length;
        int mod=1000000007;
        int[] left1=new int[n];
        int[] right1=new int[n];

        for(int i=0;i<n;i++){
            while(!st.isEmpty() && arr[st.peek()]>arr[i]){
                st.pop();
            }
            left1[i]=st.isEmpty()? -1 : st.peek();
            st.push(i);
        }
        st.clear();
         for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            right1[i]=st.isEmpty()? n : st.peek();
            st.push(i);
        }
        long sum1=0;
        for(int i=0;i<n;i++){
            long leftcount=i-left1[i];
            long rightcount=right1[i]-i;
            long contri=leftcount*rightcount;
            contri=(contri*arr[i]);
            sum1=sum1+contri;
        }
        st.clear();

//sum of subarray maximum
        int[] left2=new int[n];
        int[] right2=new int[n];

        for(int i=0;i<n;i++){
            while(!st.isEmpty() && arr[st.peek()]<arr[i]){
                st.pop();
            }
            left2[i]=st.isEmpty()? -1 : st.peek();
            st.push(i);
        }
        st.clear();
         for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()]<=arr[i]){
                st.pop();
            }
            right2[i]=st.isEmpty()? n : st.peek();
            st.push(i);
        }
        long sum2=0;
        for(int i=0;i<n;i++){
            long leftcount=i-left2[i];
            long rightcount=right2[i]-i;

            long contri=leftcount*rightcount;
            contri=(contri*arr[i]);
            sum2=(sum2+contri);

        }
        return sum2-sum1;
    }
}