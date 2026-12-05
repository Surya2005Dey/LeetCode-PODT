// class Solution {
//     public String resultingString(String s) {
//         StringBuilder sb = new StringBuilder();
//         int n=s.length();
//         sb.append(s.charAt(0));
//         for(int i=1;i<n;i++){
//             char c2=s.charAt(i);
//             if(sb.length()==0) {
//                 sb.append(c2);
//                 continue;
//             }
//             char c1=sb.charAt(sb.length()-1);
            
//             if(Math.abs(c2-c1)==1 || Math.abs(c2-c1)==25){
//                 sb.deleteCharAt(sb.length() - 1);
//                 continue;
//             }
//             sb.append(c2);
//         }
//         return sb.toString();
//     }
// }



class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();

        for(char ch: s.toCharArray()){
            if(sb.length()>0){
                int diff= Math.abs(sb.charAt(sb.length()-1)-ch);
                if(diff == 1 || diff == 25){
                    sb.deleteCharAt(sb.length()-1);
                    continue;
                }
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}
//done