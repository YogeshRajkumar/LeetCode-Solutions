class Solution {
    public int differenceOfSum(int[] arr) {
        int sum=0;
        int digit=0;
        for(int i:arr){
            sum+=i;
            while(i>0){
                digit+=i%10;
                i/=10;
            }
        }
        return sum-digit;
    }
}