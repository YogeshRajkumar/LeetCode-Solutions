class Solution {
    public int findDuplicate(int[] arr) {
        HashSet<Integer> obj=new HashSet<>();
        for(int i:arr){
            if(obj.contains(i)){
                return i;
            }
            obj.add(i);
        }
        return -1;
    }
}