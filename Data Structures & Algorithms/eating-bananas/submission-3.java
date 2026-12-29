class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int ansMin = -1;
        int l = 1;
        int maxVal = Integer.MIN_VALUE;
        for(int i=0; i<piles.length; i++){
           maxVal = Math.max(maxVal, piles[i]);
        }
        int r = maxVal;

        while(l <= r){
            int mid = l + (r - l) / 2;
            
            // check mid take eating rate of k bananas per hour
            long actualHour = 0;
            for(int i=0; i<piles.length; i++){
                actualHour += Math.ceil((double)piles[i] / (double)mid);
                // early termination
                if(actualHour > h){
                    break;
                }
            }

            if(actualHour <= h){
                r = mid - 1;
                ansMin = mid;
            } else if(actualHour > h){
                l = mid + 1;
            }
        }

        return ansMin;
    }
}
