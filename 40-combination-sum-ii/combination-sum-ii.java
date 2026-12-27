class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<Integer>list=new ArrayList();
        List<List<Integer>> ans=new ArrayList();
        Arrays.sort(candidates);
        fun(0,candidates,target,list,ans);
        return ans;
        
    }

    public static void fun(int ind,int[] arr,int tar,List<Integer>list, List<List<Integer>>ans){
        if(tar==0){
            ans.add(new ArrayList(list));
            return;
        }

        for(int i=ind;i<arr.length;i++){
            if(i>ind && arr[i]==arr[i-1]) continue;

            if(arr[i]>tar) break;
            list.add(arr[i]);
            fun(i+1,arr,tar-arr[i],list,ans);
            list.remove(list.size()-1);
                    
    }
    }
}