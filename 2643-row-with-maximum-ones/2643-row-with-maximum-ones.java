class Solution {
    public int[] rowAndMaximumOnes(int[][] arr) {
        int r=arr.length;
        int c=arr[0].length;
        int idx=-1;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<r;i++){
            int sum=0;
            for(int j=0;j<c;j++){
                sum+=arr[i][j];
            }
            if(max<sum){
                idx=i;
                max=sum;
            }
        }
        return new int[]{idx,max};

        // int max=Integer.MIN_VALUE;
        // int idx=-1;
        // int r=arr.length;
        // int c=arr[0].length;
        // for(int i=0;i<r;i++){
        //     int count=0;
        //     for(int j=0;j<c;j++){
        //         if(arr[i][j]==1){
        //             count++;
        //         }
        //     }
        //     if(max<count){
        //         max=count;
        //         idx=i;
        //     }
        // }
        // return new int[]{idx,max};
    }
}