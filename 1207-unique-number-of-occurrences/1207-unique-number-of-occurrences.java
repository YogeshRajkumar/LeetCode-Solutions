class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        Map<Integer,Integer> obj=new HashMap<>();
        for(int i:arr){
            obj.put(i,obj.getOrDefault(i,0)+1);
        }
        Set<Integer> set=new HashSet<>();
        for(int i:obj.values()){
            if(!set.add(i)){
                return false;
            }
        }
        return true;
    }
}