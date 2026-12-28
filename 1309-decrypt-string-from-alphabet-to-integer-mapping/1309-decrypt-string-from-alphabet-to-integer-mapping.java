class Solution {
    public String freqAlphabets(String s) {
        String ans = "";       
        char ch = 'a';
        char ch1 = 'j';
        for(int i = 0; i<s.length(); i++){
            int q = s.charAt(i)-'0';
           if((i+2)<s.length() && s.charAt(i+2) == '#' ){
              q = q * 10 + (s.charAt(i + 1) - '0');
                ans += (char) (ch1 + q - 10);
                i += 2;
            } else {
                ans += (char) (ch + q - 1);
            }
            
        }
        return ans;
    }
}