class Solution {
    public int generateKey(int num1, int num2, int num3) {
        int ans=0;
        int place=1;
        for(int i=1;i<=4;i++){
            int a=num1%10;
            int b=num2%10;
            int c=num3%10;

            ans+=Math.min(a,Math.min(b,c))*place;

            num1/=10;
            num2/=10;
            num3/=10;
            place*=10;



        }
        return ans;
        
    }
}