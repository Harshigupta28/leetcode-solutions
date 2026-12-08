class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;
        long total = 0;

        // Calculate total sum
        for(int i = 0; i < n; i++){
            total += nums[i];
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int answer = 0;

        for(int i = 0; i < n; i++){

            // Update left sum
            leftSum += nums[i];

            // Calculate right sum
            long rightSum = total - leftSum;

            // Calculate both averages
            long leftAvg = leftSum / (i + 1);
            long rightAvg = 0;

            if(i != n - 1){
                rightAvg = rightSum / (n - i - 1);
            }

            // Find average difference
            long diff = Math.abs(leftAvg - rightAvg);

            // Update minimum difference
            if(diff < minDiff){
                minDiff = diff;
                answer = i;
            }
        }

        return answer;
    }
}