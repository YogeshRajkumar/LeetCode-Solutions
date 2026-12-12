class Solution {
    public List<List<Integer>> findDisappearedNumbers(int[] arr, int start, int end) {
        Set<Integer> obj=new HashSet<>();
        for(int i:arr){
            obj.add(i);
        }
        List<List<Integer>> res=new ArrayList<>();
        int i=start;
        while(i<=end){
            if(obj.contains(i)){
                i++;
                continue;
            }
            int s=i;
            while(i<=end && !obj.contains(i)){
                i++;
            }
            res.add(Arrays.asList(s,i-1));
            
        }
        return res;
    }
}