class Solution {
    public char[][] rotateTheBox(char[][] bg) {
        int r=bg.length;
        int c=bg[0].length;
        for(int i=r-1;i>=0;i--){
            int space=c-1;
            for(int j=c-1;j>=0;j--){
                if(bg[i][j]=='*'){
                    space=j-1;
                }
                else if(bg[i][j]=='#'){
                    bg[i][j]='.';
                    bg[i][space]='#';
                    space--;
                }  
            }
        }
        char[][] ans = new char[c][r];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                ans[j][r-1-i]=bg[i][j];
            }
        }
         return ans; 
    }
}