class Solution {

   void getAllParts(String s, List<String> partitions,List<List<String>> ans){
         int n = s.length();

         if(s.length() == 0){
            ans.add(new ArrayList<>(partitions));
            return;
         }
       for(int i=0;i<n;i++){
        String part = s.substring(0,i+1);
        if(isPalindrome(part)){
            partitions.add(part);
            getAllParts(s.substring(i+1),partitions,ans);
            partitions.remove(partitions.size() - 1);
        }

       }
   }
   
     boolean isPalindrome(String s){
        int low =0,high = s.length()-1;
        while(low < high){
          if(s.charAt(low) != s.charAt(high)){
            return false;
          }
          low++;
          high--;
        }
        return true;
     }

    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        List<String> partitions = new ArrayList<>();

        getAllParts(s,partitions,ans);

        return ans;
    }
}