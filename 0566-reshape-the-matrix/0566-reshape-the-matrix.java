class Solution {
    public int[][] matrixReshape(int[][] arr, int r, int c) {
        int row=arr.length;
        int col=arr[0].length;
        if(row*col!=r*c){
            return arr;
        }
        int[][] res=new int[r][c];
        int n=row*col;
        for(int i=0;i<n;i++){
            res[i/c][i%c]=arr[i/col][i%col];
        }
        return res;

        // int row=arr.length;
        // int col=arr[0].length;
        // if(r*c!=row*col){
        //     return arr;
        // }
        // int[][] res=new int[r][c];
        // int count=0;
        // for(int i=0;i<row;i++){
        //     for(int j=0;j<col;j++){
        //         res[count/c][count%c]=arr[i][j];
        //         count++;
        //     }
        // }
        // return res;
    }
}