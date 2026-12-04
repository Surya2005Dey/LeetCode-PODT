// class Solution {
//     public String reverseVowels(String s) {
//         int n=s.length();
//         StringBuilder sb = new StringBuilder(s);
//         int i=0;
//         int j=n-1;
//         while(i<j){
//             while(i < j && !isVowel(sb.charAt(i))) i++;
//             while(i<j && !isVowel(sb.charAt(j))) j--;
//             if(i<j){
//             char temp=sb.charAt(i);
//             sb.setCharAt(i,sb.charAt(j));
//             sb.setCharAt(j,temp);
//             i++;
//             j--;
//             }
//        }    
//        return sb.toString();       
//     }
//     public boolean isVowel(char c){
//          return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' ||
//               c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U';
//     }
// }


class Solution {
    public String reverseVowels(String s) {
        char[] arr = s.toCharArray();

        int i = 0;
        int j = arr.length - 1;

        while (i < j) {
            while (i < j && !isVowel(arr[i])) i++;
            while (i < j && !isVowel(arr[j])) j--;

            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++;
            j--;
        }

        return new String(arr);
    }

    private boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' ||
               c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U';
    }
}