class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
      boolean on[] = new boolean[101];
      for(int i = 0; i<bulbs.size(); i++){
        int bulb = bulbs.get(i);
        on[bulb] = !on[bulb];
      }
      for(int i = 1; i<=100; i++){
        if(on[i]){
            ans.add(i);
        }
      }
        return ans;
    }
}