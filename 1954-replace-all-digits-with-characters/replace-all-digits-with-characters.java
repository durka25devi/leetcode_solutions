class Solution {
    public String replaceDigits(String s) {
       char arr[]=s.toCharArray();
       for(int i=1;i<arr.length;i+=2){
        char ch=arr[i-1];
        int dig=arr[i]-'0';
        arr[i]=(char)(ch+dig);
       }
        return new String(arr);
       }
       
}