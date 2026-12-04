class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] countM= new int[26];

        for(int i=0;i<magazine.length();i++){
            countM[magazine.charAt(i)-'a']++;
        }
        for(int i=0;i<ransomNote.length();i++){
            char c=ransomNote.charAt(i);
            if(countM[c-'a']==0) return false;
           countM[c-'a']--;
        }
        return true;
    }
}