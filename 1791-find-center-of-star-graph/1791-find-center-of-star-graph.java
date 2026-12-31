class Solution {
    public int findCenter(int[][] edges) {
        for(int i = 0; i < 2; i++){
            for(int j = 0; j < 2; j++){
                if(edges[1][j] == edges[0][i]) return edges[0][i];
            }
        }
        return 0;
    }
}