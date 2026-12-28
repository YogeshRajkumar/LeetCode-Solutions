class Solution {
    public int alternateDigitSum(int n) {
        boolean flag=Fn(n);
        int sum=0;
        while(n>0){
            if(flag){
                sum+=(n%10);
                flag=false;
            }
            else{
                sum-=(n%10);
                flag=true;
            }
            n/=10;
        }
        return sum;
    }
    public boolean Fn(int n){
        int count=0;
        while(n>0){
            n/=10;
            count++;
        }
        if(count%2==0){
            return false;
        }
        return true;
    }
}