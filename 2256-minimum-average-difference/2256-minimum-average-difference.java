// class Solution {
//     public int minimumAverageDifference(int[] nums) {
//         int n = nums.length;
//         long[] sum = new long[n];
//         sum[0] = nums[0];
//         for (int i = 1; i < n; i++) {
//             sum[i] = sum[i - 1] + nums[i];
//         }
//         long diff = Long.MAX_VALUE;
//         int ind = -1;        
//         for (int i = 0; i < n; i++) {
//             long fAvg = sum[i] / (i + 1);
//             long lAvg = 0;
//             if (i != n - 1) {
//                 lAvg = (sum[n - 1] - sum[i]) / (n - 1 - i);
//             }
//             long curDiff = Math.abs(fAvg - lAvg);

//             if (curDiff < diff) {
//                 diff = curDiff;
//                 ind = i;
//             }
//         }

//         return ind;
//     }
// }


class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int answer = 0;
        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long leftAvg = leftSum / (i + 1);
            long rightAvg = 0;
            if (i != n - 1) {
                rightAvg = (totalSum - leftSum) / (n - i - 1);
            }
            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < minDiff) {
                minDiff = diff;
                answer = i;
            }
        }

        return answer;
    }
}