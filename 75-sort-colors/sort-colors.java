class Solution {
  public void swap(int[]nums,int n1,int n2){
    int temp = nums[n1];
    nums[n1] = nums[n2];
    nums[n2] = temp;
  }
  
    public void sortColors(int[] nums) {
       int low = 0;
       int mid = 0;
       int high = nums.length-1;
       while(mid<=high){
        if(nums[mid]==0){
          swap(nums,mid,low);
          mid++;
          low++;
        }else if(nums[mid]==1){
                mid++;
        }else{
          swap(nums,mid,high);
          high--;
        }
       }
    }
}