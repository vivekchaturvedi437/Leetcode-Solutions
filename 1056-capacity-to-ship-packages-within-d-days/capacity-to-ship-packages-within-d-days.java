class Solution {
    public int shipWithinDays(int[] weights, int days) {

     int low = 0;
     int high = 0;

     for(int i=0; i<weights.length; i++){
        low = Math.max(low, weights[i]);
        high += weights[i];
     }

     int ans = high;

     while(low <= high){

        int mid = low+(high-low)/2;

        int sum = 0;
        int day = 1;
        
        for(int i=0; i<weights.length; i++){

            if(sum + weights[i] <= mid){
                sum += weights[i];
            } 
            else {
                day += 1;
                sum = weights[i];
            }
          }
          if(day <= days){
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