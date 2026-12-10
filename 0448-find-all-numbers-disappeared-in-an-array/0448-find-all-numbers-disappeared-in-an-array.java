class Solution {
    public List<Integer> findDisappearedNumbers(int[] arr) {
        List<Integer> obj=new ArrayList<>();
        int n=arr.length;
        boolean[] freq=new boolean[n+1];
        for(int i:arr){
            freq[i]=true;
        }
        for(int i=1;i<=n;i++){
            if(!freq[i]){
                obj.add(i);
            }
        }
        return obj;
    }
}