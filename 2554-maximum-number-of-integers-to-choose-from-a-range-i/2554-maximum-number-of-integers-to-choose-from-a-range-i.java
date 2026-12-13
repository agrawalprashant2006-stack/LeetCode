class Solution {
    public int maxCount(int[] banned, int n, int maxSum) {
         boolean arr[] = new boolean[10001];

        for(int i = 0; i < banned.length; i++) {
            arr[banned[i]] = true;
        }

         int sum = 0;
         int c =0;
        for(int i = 1; i<=n; i++){
            if(!arr[i] && sum+i<=maxSum){
                    sum+=i;
                    c++;
                }
        }
        return c;
    }
}