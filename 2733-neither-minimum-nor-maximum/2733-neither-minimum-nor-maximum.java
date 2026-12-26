class Solution {
    public int findNonMinOrMax(int[] arr) {
        int max=-1;
        int min=101;
        int mid=-1;
        for(int i:arr){
            if(max<i){
                max=i;
            }
            if(min>i){
                min=i;
            }
        }
        for(int i:arr){
            if(max!=i && min!=i){
                mid=i;
                break;
            }
        }
        return mid;
    }
}