class Solution {

    public boolean possible(int[] bloomDays, int day, int m, int k){

        int count=0, noOfB=0;

        for(int i=0; i<bloomDays.length; i++){
            if(bloomDays[i] <= day){
                count++;
            } else {
                noOfB += count/k;
                count = 0;
            }
        }
        noOfB += count/k;
        return noOfB >= m;
    }

    public int minDays(int[] bloomDay, int m, int k) {

        int n = bloomDay.length;

        if((long) m*k > n){
            return -1;
        }

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for(int i=0; i<n; i++){
            min = Math.min(min, bloomDay[i]);
            max = Math.max(max, bloomDay[i]);
        }

        int low = min, high = max, ans = high;

        while(low <= high){
            int mid = low+(high-low)/2;

            if(possible(bloomDay, mid, m, k)){
                ans = mid;
                high = mid-1;
            } else {
                low = mid+1;
            }
        }
        return ans;
    }
}