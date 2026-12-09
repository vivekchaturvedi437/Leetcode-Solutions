class Solution {
    public int smallestDivisor(int[] nums, int threshold) {

        int largest = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            largest = Math.max(nums[i], largest);
        }

        int low = 0, high = largest;
        int ans = 0;

        while(low <= high){
            
            int mid = low+(high-low)/2;

            int sum = 0;

            for(int j=0; j<nums.length; j++){
                sum += Math.ceil((double)nums[j]/mid);
            }
            if(sum <= threshold){
                ans = mid;
                high = mid-1;
            }
            else {
                low = mid+1;
            }
        }
        return ans;
    }
}