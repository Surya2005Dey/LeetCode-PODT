class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb=new StringBuilder();
        int n=words.length;
        for(int i=0;i<n;i++){
            String word=words[i];
            sb.append(word);
            if (sb.length() > s.length()) return false;
            if(sb.toString().equals(s)) return true;
        }
        return false;
    }
}


// //More optimal because no extra space
// class Solution {
//     public boolean isPrefixString(String s, String[] words) {
//         int i = 0;
//         for (String word : words) {
//             for (char ch : word.toCharArray()) {
//                 if (i >= s.length() || s.charAt(i) != ch) {
//                     return false;
//                 }
//                 i++;
//             }
//             if (i == s.length()) {
//                 return true;
//             }
//         }
//         return false;
//     }
// }


// class Solution {
//     public boolean isPrefixString(String s, String[] words) {
//         int i = 0;
//         for (String word : words) {
//             for (int j = 0; j < word.length(); j++) {
//                 if (i >= s.length() || s.charAt(i) != word.charAt(j)) {
//                     return false;
//                 }
//                 i++;
//             }
//             if (i == s.length()) {
//                 return true;
//             }
//         }
//         return false;
//     }
// }

//DONE