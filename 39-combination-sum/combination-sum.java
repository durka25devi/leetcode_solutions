class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> ans=new ArrayList();
        List<Integer> ds=new ArrayList();
        function(0,target,ans,ds,candidates);
        return ans;
        
    }
    public static void function(int ind,int target,List<List<Integer>>ans, List<Integer>ds,int[] nums){
        if(ind>=nums.length){
            if(target==0) ans.add(new ArrayList<>(ds));
            return;
        }

//pick
if(nums[ind]<=target){
    ds.add(nums[ind]);
       function(ind,target-nums[ind],ans,ds,nums);
       //backtrack
       ds.remove(ds.size()-1);

}
//not pick
function(ind+1,target,ans,ds,nums);
    }

}