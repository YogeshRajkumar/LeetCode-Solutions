class Solution {
    public List<Integer> addToArrayForm(int[] arr, int k) {
        int i=arr.length-1;
        List<Integer> res=new ArrayList<>();
        while(i>=0 || k>0){
            if(i>=0){
                k+=arr[i--];
            }
            res.add(k%10);
            k/=10;
        }
        Collections.reverse(res);
        return res;
    }
}