class Solution {
    public int minimumAverageDifference(int[] nums) {
        long minDiff = Integer.MAX_VALUE;
        int ans = 0;
        long total = 0;
        for(int i = 0; i<nums.length; i++){
            total+=nums[i];
        }
         long sum1 = 0;
        for(int i = 0; i<nums.length; i++){
           sum1+=nums[i];
            long avg1 = sum1/(i+1);
            long sum2 = total-sum1;
            long avg2 = (i == nums.length - 1) ? 0 : sum2 / (nums.length - i - 1);
            long diff = Math.abs(avg1-avg2);
            if(diff<minDiff){
                minDiff = diff;
                ans = i;
            }
        }
        return ans;
    }
}