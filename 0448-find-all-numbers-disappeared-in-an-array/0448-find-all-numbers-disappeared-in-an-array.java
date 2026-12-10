class Solution {
    public List<Integer> findDisappearedNumbers(int[] arr) {
        int n=arr.length;
        boolean[] freq=new boolean[n+1];
        for(int i:arr){
            freq[i]=true;
        }
        List<Integer> obj=new ArrayList<>();
        for(int i=1;i<=n;i++){
            if(!freq[i]){
                obj.add(i);
            }
        }
        return obj;
    }
}