class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int low =0,high = arr.length-1;
        int max=0,idx=0;
        while(low<high){
             if(arr[low]<arr[high]){
                idx=high;
                low++;
             } else {
                idx=low;
                high--;
             }
        }
        return idx;
    }
}