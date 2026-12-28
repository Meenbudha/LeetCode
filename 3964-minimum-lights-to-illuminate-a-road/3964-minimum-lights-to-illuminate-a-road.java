class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

    
        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n, i + v + 1);

                diff[left]++;
                diff[right]--;
            }
        }

        diff[n]++;

        int coverage = 0;
        int count = 0;
        int ans = 0;

        for (int i = 0; i <= n; i++) {
            coverage += diff[i];

            if (coverage > 0) {
                ans += (count + 2) / 3;
                count = 0;
            } else {
                count++;
            }
        }

        return ans;
    }
}