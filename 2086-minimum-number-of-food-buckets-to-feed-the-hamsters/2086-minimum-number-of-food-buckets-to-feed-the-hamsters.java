// class Solution {
//     public int minimumBuckets(String hamsters) {
//         StringBuilder sb = new StringBuilder(hamsters);
//         int food = 0;
//         int n = sb.length();

//         for (int i = 0; i < n; i++) {
//             if (sb.charAt(i) != 'H')
//                 continue;

//             if (i > 0 && sb.charAt(i - 1) == 'F')
//                 continue;

//             if (i < n - 1 && sb.charAt(i + 1) == '.') {
//                 sb.setCharAt(i + 1, 'F');
//                 food++;
//             }else if (i > 0 && sb.charAt(i - 1) == '.') {
//                 sb.setCharAt(i - 1, 'F');
//                 food++;
//             }else {
//                 return -1;
//             }
//         }

//         return food;
//     }
// }


class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();

        int count = 0;
        int i = 0;

        while (i < n) {
            if (hamsters.charAt(i) == 'H') {
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    count++;
                    i += 3;
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    count++;
                    i += 1;
                } else {
                    return -1;
                }
            } else {
                i++;
            }
        }

        return count;
    }
}

//Done