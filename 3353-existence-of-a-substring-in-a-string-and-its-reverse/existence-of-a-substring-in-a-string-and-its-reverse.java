class Solution {
    public boolean isSubstringPresent(String s) {
      for(int i=0;i<s.length()-1;i++){
        char first=s.charAt(i);
        char second=s.charAt(i+1);

        String ori=""+first+second;
        String rev=""+second+first;

        if(s.contains(rev)) return true;
      }
        
      return false;
        
    }
}