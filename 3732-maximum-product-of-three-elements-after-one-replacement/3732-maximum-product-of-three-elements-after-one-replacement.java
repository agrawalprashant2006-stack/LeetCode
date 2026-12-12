class Solution {
    public long maxProduct(int[] nums) {
        int max1=Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;
        int max3=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            int val=Math.abs(nums[i]);
            if(val>=max1){
                max3=max2;
                max2=max1;
                max1=val;   
            }else if(val>=max2){
                max3=max2;
                max2=val;
            }else if(val>=max3){
                max3=val;
            }

        }
        max1=Math.abs(max1);
        max2=Math.abs(max2);
        max3=Math.abs(max3);

        if(max1<max2 && max1<max3){
            return ((long)max2*max3*100000);
        }else if(max2<max1 && max2<max3){
            return ((long)max1*max3*100000);
        }else{
            return ((long)max1*max2*100000);
        }
        
    }
}