class Solution {
    public int findTheWinner(int n, int k) {
        List<Integer> ls = new ArrayList<>();

        for(int i = 1; i <= n; i++){
            ls.add(i);
        }

        int i = 0;

        while(ls.size() != 1){
            i = (i + k-1) % ls.size();
            ls.remove(i);
        }
        return ls.get(0);
    }
}