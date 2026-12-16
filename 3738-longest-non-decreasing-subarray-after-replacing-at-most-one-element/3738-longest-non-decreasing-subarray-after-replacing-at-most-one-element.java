// class Solution {
//     public int longestSubarray(int[] nums) {
//         int n=nums.length;
//          if (n == 1) return 1;
//         int[] pre= new int[n];
//         int[] suf= new int[n];
//         pre[0] = 1;
//         suf[n - 1] = 1;
//          int ans = 1;
//         // Prefix array
//         for (int i = 1; i < n; i++) {
//             pre[i] = 1;
//             if (nums[i] >= nums[i - 1]) {
//                 pre[i] = pre[i - 1] + 1;
//             }
//             ans = Math.max(ans, pre[i]);
//         }
//         // Suffix array
//         for (int i = n - 2; i >= 0; i--) {
//             suf[i] = 1;
//             if (nums[i] <= nums[i + 1]) {
//                 suf[i] = suf[i + 1] + 1;
//             }
//         }

//         for (int i = 0; i < n; i++) {
//             int left = 0;
//             int right = 0;
//             if (i > 0) {
//                 left = pre[i - 1];
//             }
//             if (i < n - 1) {
//                 right = suf[i + 1];
//             }
//             // Replace nums[i] to extend one side
//             ans = Math.max(ans, left + 1);
//             ans = Math.max(ans, right + 1);
            
//             if (i > 0 && i < n - 1) { // Replace nums[i] to join both sides
//                 if (nums[i - 1] <= nums[i + 1]) {
//                     ans = Math.max(ans, left + right + 1);
//                 }
//             }
//         }
//         return ans;
//     }
// }


class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int prevSubarrayLen = 0;
        int i = 0;
        int result = 1;

        while (i < n) {
            int j = i;
            while (j + 1 < n && nums[j] <= nums[j + 1])
                j++;

            int len = j - i + 1;
            result = Math.max(result, Math.min(len + 1, n));

            // Case 2: explore merging
            if (i >= 2) {
                boolean changeLeft = (nums[i - 2] <= nums[i]);
                boolean changeCurr = (i + 1 < n) && (nums[i - 1] <= nums[i + 1]);
                if (changeLeft || changeCurr) {
                    result = Math.max(result, prevSubarrayLen + len);
                }
            }
            prevSubarrayLen = len;
            i = j + 1;
        }

        return result;
    }
}