class Solution {
    public int[] numberOfPairs(int[] arr) {
        int[] freq=new int[101];
        for(int i:arr){
            freq[i]++;
        }
        int pair=0;
        int left=0;
        for(int i:freq){
            pair+=i/2;
            left+=i%2;
        }
        return new int[]{pair,left};
    }
}