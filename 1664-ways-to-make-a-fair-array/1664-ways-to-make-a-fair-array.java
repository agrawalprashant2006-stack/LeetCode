class Solution {
    public int waysToMakeFair(int[] nums) {
        int sum1 = 0;
        int sum2 = 0;
        for(int i = 0; i<nums.length; i++){
            if(i%2 == 0){
                sum1 += nums[i];
            }else{
                sum2 += nums[i];
            }
        }
        int c = 0;
        int left1 = 0;
        int left2 = 0;
        for(int i = 0; i<nums.length; i++){
            if(i%2 == 0){
                sum1-=nums[i];
            }else{
                sum2-=nums[i];
            }
            if(left1 + sum2 == left2 + sum1){
                c++;
            }
            if(i%2 == 0){
                left1+=nums[i];
            }else{
                left2+=nums[i];
            }
        }
        return c;
    }
}