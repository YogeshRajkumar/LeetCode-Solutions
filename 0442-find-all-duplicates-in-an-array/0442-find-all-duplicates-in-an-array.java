class Solution {
    public List<Integer> findDuplicates(int[] arr) {
        List<Integer> res=new ArrayList<>();
        boolean[] freq=new boolean[arr.length+1];
        for(int i:arr){
            if(freq[i]){
                res.add(i);
            }
            freq[i]=true;
        }
        return res;
    }
}