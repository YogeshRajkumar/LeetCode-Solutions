class Solution {
    public int minOperations(int[] arr, int x) {
        int total=0;
        for(int i:arr){
            total+=i;
        }
        int target=total-x;
        int n=arr.length;
        if(target==0){
            return n;
        }
        if(target<0){
            return -1;
        }
        int l=0;
        int r=0;
        int sum=0;
        int max=-1;
        while(r<n){
            sum+=arr[r];
            while(sum>target){
                sum-=arr[l++];
            }
            r++;
            if(target==sum){
                max=Math.max(max,r-l);
            }
        }
        return max==-1 ? -1 : n-max;
    }
}