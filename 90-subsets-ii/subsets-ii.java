class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        List<List<Integer>> ans=new ArrayList();
        List<Integer> l=new ArrayList();
        Arrays.sort(nums);
        subsequence(ans,l,0,nums);
        return ans;
        
    }
    public static void subsequence(List<List<Integer>>ans, List<Integer>l, int ind, int[] nums){
        if(ind>=nums.length){
            ans.add(new ArrayList<>(l));
            return;
        }
        l.add(nums[ind]);
        subsequence(ans,l,ind+1,nums);
        l.remove(l.size()-1);
        while(ind+1<nums.length && nums[ind]==nums[ind+1]) ind++;
        subsequence(ans,l,ind+1,nums);
    }
}