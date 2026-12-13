class Solution {
    public int waysToSplitArray(int[] arr) {
        long sum=0;
        for(int i:arr){
            sum+=i;
        }
        int count=0;
        int n=arr.length-1;
        long left=0;
        for(int i=0;i<n;i++){
            left+=arr[i];
            if(left>=sum-left){
                count++;
            }
        }
        return count;

        // long sum=0;
        // int n=arr.length;
        // long[] res=new long[n];
        // for(int i:arr){
        //     sum+=arr[i];
        //     res[i]=sum;
        // }
        // int count=0;
        // for(int i=0;i<n-1;i++){
        //     if(res[i]>=res[n-1]-res[i]){
        //         count++;
        //     }
        // }
        // return count;
    }
}