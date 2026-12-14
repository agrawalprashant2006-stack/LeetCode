class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int n = arr.length;
        List<Integer> ans = new ArrayList<>();
        int lo = 0;
        int hi = n-1;
        while(hi-lo >= k){
            if(Math.abs(arr[lo]-x)<=Math.abs(arr[hi]-x)){
                hi--;
            }else{
                lo++;
            }
        }
        for(int i = lo; i<=hi; i++){
            ans.add(arr[i]);
        }
        return ans;
    }
}