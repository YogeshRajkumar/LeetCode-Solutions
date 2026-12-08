class Solution {
    public int longestConsecutive(int[] arr) {
        Set<Integer> obj=new HashSet<>();
        for(int i:arr){
            obj.add(i);
        }
        int max=0;
        for(int i:obj){
            if(!obj.contains(i-1)){
                int count=1;
                while(obj.contains(i+count)){
                    count++;
                }
                max=Math.max(max,count);
            }
        }
        return max;
    }
}