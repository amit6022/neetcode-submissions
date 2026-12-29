class Solution {
    public int search(int[] nums, int target) {
    
      int res = -1;
      int st = 0;
      int end = nums.length - 1;
      while(st <= end){
        int mid = (st + end) / 2;
        
        if(nums[mid] == target){
            return mid;
        }
        // check which half is sorted whether left half is sorted or right half
        if(nums[st] <= nums[mid]){
            if(nums[st] <= target && target <= nums[mid]){
                end = mid;
            } else {
                st = mid + 1;
            }
        } else {
            if(nums[mid] <= target && target <= nums[end]){
                st = mid;
            } else {
                end = mid - 1;
            }
        }
      }

      return res;
    }
}
