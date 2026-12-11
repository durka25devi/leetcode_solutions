class Solution {
    public int maxFreqSum(String s) {
    int[] freq=new int[26];
    int vow=0;
    int cons=0;

    for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        freq[ch-'a']++;
    }
    for(int i=0;i<26;i++){
        char ch=(char) (i+'a');
        if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
            vow=Math.max(vow,freq[i]);
        }
        else{
            cons=Math.max(cons,freq[i]);
        }
    }
    return cons+vow;
        
    }
}