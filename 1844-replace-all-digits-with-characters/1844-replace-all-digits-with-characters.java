class Solution {
    public String replaceDigits(String s) {
        char arr[] = s.toCharArray();
        String ans = "";
        for(int i = 0; i<s.length(); i++){
            if(i%2 == 0){
                ans+=arr[i];
            }else{
                int a = arr[i-1]-'0';
                ans+=(char)(arr[i]+a);
            }
        }
        return ans;
    }
}