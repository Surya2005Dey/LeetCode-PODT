class Solution {
    public char findTheDifference(String s, String t) {
        int[] count=new int[26];
        for(int i=0;i<s.length();i++){
            count[s.charAt(i)-'a']++;
        }
        for(int i=0;i<t.length();i++){
            if(count[t.charAt(i)-'a']-1<0) return t.charAt(i);
            count[t.charAt(i)-'a']--;
        }
        return 'a';
    }
}

// class Solution {
//     public char findTheDifference(String s, String t) {
//         char ans = 0;

//         for (char c : s.toCharArray()) {
//             ans ^= c;
//         }

//         for (char c : t.toCharArray()) {
//             ans ^= c;
//         }

//         return ans;
//     }
// }