class Solution {
    public int countValidPrefixes(String s) {
        int zeroes = 0;
        int ones = 0;
        int res = 0;
        for(int i = 0; i<s.length(); i++){
            if(s.charAt(i) == '0'){
                zeroes++;
            }else{
                ones++;
            }
            if(Math.abs(ones-zeroes)<=1){
                res++;
            }
        }
        return res;
    }
}