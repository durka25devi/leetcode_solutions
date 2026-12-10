class Solution {
    public int firstMatchingIndex(String s) {
        int len=s.length();
        int i=0;
        while(i<=len/2){
            char ss=s.charAt(i);
            char e=s.charAt(len-i-1);
            if(ss==e){
                return i;
            }
            i++;

        }

        return -1;
        
    }
}