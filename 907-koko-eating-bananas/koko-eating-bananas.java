class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        int largest = Integer.MIN_VALUE;

        for(int i=0; i<piles.length; i++){
            largest = Math.max(piles[i], largest);
        }

        long low = 1, high = largest;
        long ans = largest;

        while(low <= high){
            long mid = low+(high-low)/2;

            long sum = 0;

            for(int i=0; i<piles.length; i++){
                sum += (piles[i] + mid -1) /mid;
            }

            if(sum <= h){
                                ans = mid;

                high = mid-1;
            }
            else low = mid+1;
        }
        return (int)ans;
    }
}