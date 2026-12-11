class Solution {
    public int numberOfSpecialChars(String word) {
        int[] small=new int[26];
        int[] cap=new int[26];
        int count=0;

        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
            if(ch>='a' && ch<='z'){
                small[ch-'a']++;
            }
            else{
                cap[ch-'A']++;
            }
        }

        for(int i=0;i<26;i++){
            if(small[i]>0 && cap[i]>0) count++;
        }
        
        return count;
    }
}