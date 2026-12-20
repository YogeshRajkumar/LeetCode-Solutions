class Solution {
    public int deleteGreatestValue(int[][] arr) {
        for(int[] i:arr){
            Arrays.sort(i);
        }
        int sum=0;
        int row=arr.length;
        int col=arr[0].length;
        for(int i=0;i<col;i++){
            int max=0;
            for(int j=0;j<row;j++){
                max=Math.max(max,arr[j][i]);
            }
            sum+=max;
        }
        return sum;
    }
}