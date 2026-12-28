class Solution {

     void addSubsets(int[] nums,List<Integer>current,int idx,List<List<Integer>> ans){
          ans.add(new ArrayList<>(current));
          for(int i=idx;i<nums.length;i++){
            current.add(nums[i]);
            addSubsets(nums,current,i+1,ans);
            current.remove(current.size()-1);
          }
     }




    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        addSubsets(nums,current, 0,ans);
        return ans;
    }
}