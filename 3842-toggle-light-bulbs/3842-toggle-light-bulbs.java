class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] on = new int[101];

        for(int b : bulbs){
            on[b] ^= b;
        }
        List<Integer> ans = new ArrayList<>();

        for(int i = 0; i < on.length; i++){
            if(on[i] != 0) ans.add(i);
        }
        return ans;
    }
}