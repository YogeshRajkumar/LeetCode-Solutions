class Solution {
    public int[][] transpose(int[][] arr) {
        int r=arr.length;
        int c=arr[0].length;
        int[][] res=new int[c][r];
        for(int i=0;i<c;i++){
            for(int j=0;j<r;j++){
                res[i][j]=arr[j][i];
            }
        }
        return res;
    }
}