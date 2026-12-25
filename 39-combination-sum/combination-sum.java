class Solution {

   void getAllCombinations(int[] arr,int idx,int target, List<Integer>combine,List<List<Integer>>ans){

        if(target == 0){
            ans.add(new ArrayList<>(combine));
            return;
        }

        if(idx == arr.length|| target < 0){
            return;
        }
        combine.add(arr[idx]);
        getAllCombinations(arr,idx,target-arr[idx],combine,ans);
        combine.remove(combine.size()-1);
        getAllCombinations(arr,idx+1,target,combine,ans); 
   }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer> combinations = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();

        getAllCombinations(candidates,0,target,combinations,ans);
        return ans;

    }
}