class Solution {
    public int findMin(int[] nums) {
      int minAns = Integer.MAX_VALUE;
      int st = 0;
      int end = nums.length - 1;
      while(st <= end){
        int mid = (st + end) / 2;

        if(nums[st] <= nums[mid]){ // left half is sorted
          minAns = Math.min(minAns, nums[st]);
          st = mid + 1;
        } else { // right half is sorted
          minAns = Math.min(minAns, nums[mid]);
          end = mid - 1;
        }
      }
     
     return minAns;
    }
}
