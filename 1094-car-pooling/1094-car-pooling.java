class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int ans[] = new int[1001];
        for (int[] k : trips) {
            int left = k[1], right = k[2], pasengers = k[0];

            ans[left] += pasengers;

            ans[right] -= pasengers;

        }

        for (int i = 1; i < 1001; i++) {
            ans[i] += ans[i - 1];
          
        }
for(int i=0;i<1001;i++)  if (ans[i] > capacity)
                return false;
        return true;
    }
}