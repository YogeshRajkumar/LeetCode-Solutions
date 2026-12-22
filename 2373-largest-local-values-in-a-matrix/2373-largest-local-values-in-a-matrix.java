class Solution {
    public int[][] largestLocal(int[][] arr) {
        int n=arr.length;
        int[][] res=new int[n-2][n-2];
        for(int i=0;i<n-2;i++){
            for(int j=0;j<n-2;j++){
                int max=Integer.MIN_VALUE;
                for(int r=i;r<i+3;r++){
                    for(int c=j;c<j+3;c++){
                        max=Math.max(arr[r][c],max);
                    }
                }
                res[i][j]=max;
            }
        }
        return res;
    }
}