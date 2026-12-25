class Solution {
    public int thirdMax(int[] arr) {
        long max=-2147483649L;
        long sec=-2147483649L;
        long third=-2147483649L;
        for(int i:arr){
            if(max<i){
                third=sec;
                sec=max;
                max=i;
            }
            else if(sec<i && max!=i){
                third=sec;
                sec=i;
            }
            else if(third<i && sec!=i && max!=i){
                third=i;
            }
        }
        return third==-2147483649L ? (int)max:(int)third;
    }
}