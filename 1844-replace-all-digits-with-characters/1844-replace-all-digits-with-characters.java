// class Solution {
//     public String replaceDigits(String s) {
//         int n=s.length();
//         StringBuilder sb= new StringBuilder(s);
//         for(int i=1;i<n;i+=2){
//             int val= sb.charAt(i-1) + (sb.charAt(i) - '0');
//             sb.setCharAt(i,(char)val);
//         }
//         return sb.toString();
//     }
// }

class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();

        for (int i = 1; i < arr.length; i += 2) {
            arr[i] = (char) (arr[i - 1] + (arr[i] - '0'));
        }

        return new String(arr);
    }
}
//Done