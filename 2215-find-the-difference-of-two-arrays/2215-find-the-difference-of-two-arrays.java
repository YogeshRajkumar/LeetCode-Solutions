class Solution {
    public List<List<Integer>> findDifference(int[] arr1, int[] arr2) {
        Set<Integer> obj1=new HashSet<>();
        Set<Integer> obj2=new HashSet<>();
        for(int i:arr1){
            obj1.add(i);
        }
        for(int i:arr2){
            obj2.add(i);
        }
        List<Integer> list1=new ArrayList<>(obj1);
        List<Integer> list2=new ArrayList<>(obj2);
        list1.removeAll(obj2);
        list2.removeAll(obj1);
        return Arrays.asList(list1,list2);
        
        // List<Integer> list1=new ArrayList<>();
        // List<Integer> list2=new ArrayList<>();
        // for(int i:obj1){
        //     if(!obj2.contains(i)){
        //         list1.add(i);
        //     }
        // }
        // for(int i:obj2){
        //     if(!obj1.contains(i)){
        //         list2.add(i);
        //     }
        // }
        // return Arrays.asList(list1,list2);
    }
}