class Solution {
    public int alternateDigitSum(int n) {
        int sign=1;
        int sum=0;
        while(n>0){
            sum+=sign*(n%10);
            sign=-sign;
            n/=10;
        }
        return sign==1 ? -sum:sum;
    }

    // public int alternateDigitSum(int n) {
    //     boolean flag=Fn(n);
    //     int sum=0;
    //     while(n>0){
    //         if(flag){
    //             sum+=(n%10);
    //             flag=false;
    //         }
    //         else{
    //             sum-=(n%10);
    //             flag=true;
    //         }
    //         n/=10;
    //     }
    //     return sum;
    // }
    // public boolean Fn(int n){
    //     int count=0;
    //     while(n>0){
    //         n/=10;
    //         count++;
    //     }
    //     if(count%2==0){
    //         return false;
    //     }
    //     return true;
    // }
}