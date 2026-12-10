class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total=0;
        for(int i=0;i<nums.length;i++){
            total+=nums[i];
        }
        long left=0;
        int len=nums.length;
        long mini=Long.MAX_VALUE;
        int ind=0;

        for(int i=0;i<len;i++){
            left+=nums[i];
            long right=total-left;
            long rightavg=0;
            if(i!=len-1){
                rightavg=right/(len-i-1);

            }

            long avg=Math.abs((left/(i+1))-rightavg);
            

            if(avg<mini){
                mini=avg;
                ind=i;
                }

        }

        return ind;
        
    }
}