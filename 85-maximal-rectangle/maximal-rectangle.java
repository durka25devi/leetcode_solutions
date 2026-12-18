class Solution {
    public int maximalRectangle(char[][] matrix) {
        int row=matrix.length;
        int col=matrix[0].length;
        int[][] grid=new int[row][col];
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(matrix[i][j]=='1'){
                    grid[i][j]=1;

                    if(i>0)
                    grid[i][j]=grid[i][j]+grid[i-1][j];
                }  
                else{
                grid[i][j]=0;
            }
            }
            
        }
        int maxarea=0;
        for( int i=0;i<row;i++){
            maxarea=Math.max(maxarea, rectangle(grid[i]));
        }
        return maxarea;
    }

    public int rectangle(int[] heights){
        int n=heights.length;

        int[] pre=new int[n];
        int[] next=new int[n];

        Stack<Integer> st=new Stack();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() &&
                   heights[st.peek()] >= heights[i]) {
                st.pop();
            }
            if (st.isEmpty()) {
                pre[i] = -1;
            } else {
                pre[i] = st.peek();
            }
            st.push(i);
        }
        st.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() &&
                   heights[st.peek()] >= heights[i]) {
                st.pop();
            }
            if (st.isEmpty()) {
                next[i] = n;
            } else {
                next[i] = st.peek();
            }
            st.push(i);
        }
        int maxarea=0;
        for(int i=0;i<n;i++){
            int width=next[i]-pre[i]-1;
            int area=heights[i]*width;
            maxarea=Math.max(maxarea,area);
        }
        return maxarea; 

    }
}