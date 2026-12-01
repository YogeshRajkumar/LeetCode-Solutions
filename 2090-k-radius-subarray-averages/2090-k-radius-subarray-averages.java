class Solution {
    public int[] getAverages(int[] arr, int k) {
        int n=arr.length;
        int[] res=new int[n];
        for(int i=0;i<n;i++){
            res[i]=-1;
        }
        int win=2*k+1;
        if(n<win){
            return res;
        }
        long sum=0;
        for(int i=0;i<win;i++){
            sum+=arr[i];
        }
        res[k]=(int)(sum/win);
        for(int i=win;i<n;i++){
            sum+=arr[i];
            sum-=arr[i-win];
            res[i-k]=(int)(sum/win);
        }
        return res;
    }
}