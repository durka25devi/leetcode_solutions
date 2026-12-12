class Solution {
    public int sumOfGoodNumbers(int[] nums, int k) {
        int good=0;
        for(int i=0;i<nums.length;i++){
            int c1=i-k;
            int c2=i+k;
            if((c1 <0 || nums[c1]<nums[i] )&& (c2>=nums.length || nums[c2]<nums[i])){
                good+=nums[i];
            }
        }
        return good;
        
    }
}