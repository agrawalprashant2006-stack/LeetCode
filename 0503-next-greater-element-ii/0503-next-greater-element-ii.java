class Solution {
    public int[] nextGreaterElements(int[] nums) {
         int n = nums.length;
         Stack<Integer> s = new Stack<>();
        int nextGreater[] = new int[nums.length];
        for(int i =  2 * n - 1; i>=0; i--){
            int j = i % n;
            //1 while 
            while(!s.isEmpty() && nums[s.peek()] <= nums[j]){
               s.pop();
            }

            //2 if-else
            if(i<n){
                if(s.isEmpty()){
                    nextGreater[i] = -1;
                }else{
                    nextGreater[i] = nums[s.peek()];
                }
            }
            //3 push in s    
            s.push(j);
        }
        return nextGreater;
    }
}