class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] sum = new long[n];
        sum[0] = nums[0];
        for (int i = 1; i < n; i++) {
            sum[i] = sum[i - 1] + nums[i];
        }
        long diff = Long.MAX_VALUE;
        int ind = -1;        
        for (int i = 0; i < n; i++) {
            long fAvg = sum[i] / (i + 1);
            long lAvg = 0;
            if (i != n - 1) {
                lAvg = (sum[n - 1] - sum[i]) / (n - 1 - i);
            }
            long curDiff = Math.abs(fAvg - lAvg);

            if (curDiff < diff) {
                diff = curDiff;
                ind = i;
            }
        }

        return ind;
    }
}
