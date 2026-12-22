//bfs
class Solution {
    public int orangesRotting(int[][] grid) {
        int row=grid.length;
        int col=grid[0].length;
        Queue<int[]>q=new ArrayDeque<>();
        int fresh=0;

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(grid[i][j]==2){
                    q.offer(new int[]{i,j});
                }
                if(grid[i][j]==1) fresh++;
            }
        }
        if(fresh==0) return 0;
        int[] count = {fresh, 0};

        recursion(grid,q,count);
        if(count[0]>0) return -1;
        return count[1];
        
    }
    public static void recursion(int[][] grid, Queue<int[]>q,int[] count){
        if(q.isEmpty()) return;
        int size=q.size();
        boolean change=false;
        int[] drow={-1,0,1,0};
        int[] dcol={0,1,0,-1};
        for(int k=0;k<size;k++){
            int curr[]=q.poll();
            int r=curr[0];
            int c=curr[1];
        for(int i=0;i<4;i++){
            int nr=r+drow[i];
            int nc=c+dcol[i];

            if(nr>=0 && nr<grid.length && 
            nc>=0 && nc<grid[0].length && grid[nr][nc]==1){
                grid[nr][nc]=2;
                 q.offer(new int[]{nr,nc});
            count[0]--;
            change=true;
            }
           
        }
        }
        
        if(change) count[1]++;
        recursion(grid,q,count);

    }
}