class Solution {
    public int findTheWinner(int n, int k) {
        Queue<Integer>q=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            q.offer(i+1);
        }

        while(q.size()!=1){
            int count=1;
            while(count<k){
                q.offer(q.poll());
                count++;
            }
            q.poll();

        }
        return q.poll();

        
    }
}