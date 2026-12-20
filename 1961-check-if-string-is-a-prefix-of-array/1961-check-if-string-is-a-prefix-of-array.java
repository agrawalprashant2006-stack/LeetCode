class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String check = "";
        for(int i = 0; i<words.length; i++){
           check += words[i];
           if(check.equals(s)){
            return true;
           }
        }
        return false;
            }
}