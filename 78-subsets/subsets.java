class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> l=new ArrayList<>();
        List<Integer> list=new ArrayList();
        subsequence(l,list,0,nums);
        return l;
    }
    public static void subsequence(List<List<Integer>> l, List<Integer>list, int ind, int[] nums){
        if(ind>=nums.length){
            l.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[ind]);
        subsequence(l,list,ind+1,nums);
        list.remove(list.size()-1);
        subsequence(l,list,ind+1,nums);
    }
}