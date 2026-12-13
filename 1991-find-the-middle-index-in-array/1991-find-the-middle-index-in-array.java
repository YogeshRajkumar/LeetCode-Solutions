class Solution {
    public int findMiddleIndex(int[] arr) {
        int sum=0;
        for(int i:arr){
            sum+=i;
        }
        int left=0;
        for(int i=0;i<arr.length;i++){
            int right=sum-left-arr[i];
            if(right==left){
                return i;
            }
            left+=arr[i];
        }
        return -1;
    }
}