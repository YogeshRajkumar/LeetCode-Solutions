class Solution {
    public int minCostToMoveChips(int[] arr) {
        int odd=0;
        int even=0;
        for(int i:arr){
            if(i%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
        return Math.min(odd,even);
    }
}