class Solution {
    public int minDeletion(String s, int k) {
        int n=s.length();
        int[] freq=new int[26];
        for(int i=0;i<n;i++){
            freq[s.charAt(i)-'a']++;
        }
        int count=0;
        Arrays.sort(freq);
        for(int i=0;i<26-k;i++){
            count+=freq[i];
        }
        return count;
    }
}

//DONE