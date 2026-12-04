class Solution {
    public int firstMatchingIndex(String s) {
        int c = 0;
        int n = s.length(); 
        for(int i =0; i<s.length(); i++){
           if(s.charAt(i) == s.charAt(n-i-1)){
            c = i;
            return c;
           }else{
            continue;
           }
        }
        return -1;
    }
}