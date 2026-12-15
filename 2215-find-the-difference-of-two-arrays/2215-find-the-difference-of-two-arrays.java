class Solution {
    public List<List<Integer>> findDifference(int[] arr1, int[] arr2) {
        Set<Integer> obj1=new HashSet<>();
        for(int i:arr1){
            obj1.add(i);
        }
        Set<Integer> obj2=new HashSet<>();
        for(int i:arr2){
            obj2.add(i);
        }
        List<List<Integer>> res=new ArrayList<>();
        res.add(new ArrayList<>());
        for(int i:obj1){
            if(!obj2.contains(i) && !res.get(0).contains(i)){
                res.get(0).add(i);
            }
        }
        res.add(new ArrayList<>());
        for(int i:obj2){
            if(!obj1.contains(i) && !res.get(1).contains(i)){
                res.get(1).add(i);
            }
        }
        return res;
    }
}