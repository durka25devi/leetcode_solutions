class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        int mini=Integer.MAX_VALUE;
        int count=0;
        for(int i=0;i<arr1.length;i++)
        {  int n=1;
            for(int j=0;j<arr2.length;j++){
                int dis=Math.abs(arr1[i]-arr2[j]);
                if(dis<=d){
                    n=0;
                    break;

                }
        }
        if(n==1){
            count++;
        }
        }
        return count;
        
    }
}