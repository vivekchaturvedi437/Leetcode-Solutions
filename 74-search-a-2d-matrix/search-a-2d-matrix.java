class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        int low = 0, high = matrix.length-1;
        int row = -1;
        
        while(low <= high) {

            int mid = low+(high-low)/2;

            if(matrix[mid][0] <= target){
                low = mid+1;
                row = mid;
            }
            else{
                high = mid-1;
            }
            if(matrix[mid][0] == target) return true;
        }
        if(row == -1) return false;

            low = 0; high = matrix[0].length - 1;

            while (low <= high) {

                int mid = low + (high - low) / 2;

                if (matrix[row][mid] == target)
                    return true;

                if (matrix[row][mid] < target) {
                    low = mid + 1;
                }
                 else {
                    high = mid - 1;
                }
        }
        return false;
    }
}