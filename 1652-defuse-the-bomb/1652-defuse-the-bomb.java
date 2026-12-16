class Solution {
    public int[] decrypt(int[] arr, int k) {
        int n=arr.length;
        int[] res=new int[n];
        if(k==0){
            return res;
        }
        if(0<k){
            int sum=0;
            for(int i=1;i<=k;i++){
                sum+=arr[i];
            }
            for(int i=0;i<n;i++){
                res[i]=sum;
                sum-=arr[(i+1)%n];
                sum+=arr[(i+k+1)%n];
            }
        }
        else{
            k=-k;
            int sum=0;
            for(int i=1;i<=k;i++){
                sum+=arr[(n-i)%n];
            }
            for(int i=0;i<n;i++){
                res[i]=sum;
                sum+=arr[i];
                sum-=arr[(i-k+n)%n];
            }
        }
        return res;

        // int n=arr.length;
        // int[] res=new int[n];
        // if(k==0){
        //     return res;
        // }
        // for(int i=0;i<n;i++){
        //     int sum=0;
        //     if(k>0){
        //         for(int j=1;j<=k;j++){
        //             sum+=arr[(i+j)%n];
        //         }
        //     }
        //     else{
        //         for(int j=1;j<=-k;j++){
        //             sum+=arr[(((i-j)%n)+n)%n];//Math.floorMod(i-j,n)
        //         }
        //     }
        //     res[i]=sum;
        // }
        // return res;
    }
}