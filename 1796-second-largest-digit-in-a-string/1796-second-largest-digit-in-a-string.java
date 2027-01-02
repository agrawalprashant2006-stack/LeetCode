class Solution {
    public int secondHighest(String s) {
     ArrayList<Character> arr = new ArrayList<>();
     for(int i = 0; i<s.length(); i++){
        char ch = s.charAt(i);
        if( ch >= '0' && ch <= '9' &&  !arr.contains(ch)){
            arr.add(s.charAt(i));
        }
     }   
      if(arr.size()<2){
        return -1;
      }
      Collections.sort(arr);
      return arr.get(arr.size()-2)-'0';
    }
}