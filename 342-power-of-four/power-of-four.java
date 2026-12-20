class Solution {
    public boolean isPowerOfFour(int n) {

        if(n < 1) return false;

        long low = 0, high = 15;

        while(low <= high){

            long mid = low + (high-low)/2;

            long number = (long)Math.pow(4, mid);

            if(number == n) return true;
            else if(number < n) low = mid+1;
            else high = mid-1;
        }

        return false;
    }
}