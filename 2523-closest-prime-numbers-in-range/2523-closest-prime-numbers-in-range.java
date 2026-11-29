class Solution {
    public int[] closestPrimes(int l, int r) {
        boolean[] arr=new boolean[r+1];
        Arrays.fill(arr,true);
        for(int i=2;i<=r/i;i++){
            if(arr[i]){
                for(int j=i*i;j<=r;j+=i){
                    arr[j]=false;
                }
            }
        }
        int first=-1;
        int second=-1;
        int prev=-1;
        int diff=Integer.MAX_VALUE;
        for(int i=Math.max(2,l);i<=r;i++){
            if(arr[i]){
                if(prev!=-1 && i-prev<diff){
                    diff=i-prev;
                    first=prev;
                    second=i;
                }
                prev=i;
            }
        }
        return new int[]{first,second};
    }
}