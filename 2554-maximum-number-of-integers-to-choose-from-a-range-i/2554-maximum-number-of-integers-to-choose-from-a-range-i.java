class Solution {
    public int maxCount(int[] arr, int n, int maxSum) {
        boolean[] freq=new boolean[10001];
        for(int i:arr){
            freq[i]=true;
        }
        int sum=0;
        int count=0;
        for(int i=1;i<=n;i++){
            if(!freq[i]){
                count++;
                sum+=i;
            }
            if(sum>maxSum){
                count--;
                break;
            }
        }
        return count;

        // HashSet<Integer> obj=new HashSet<>();
        // for(int i:arr){
        //     obj.add(i);
        // }
        // int sum=0;
        // int count=0;
        // for(int i=1;i<=n;i++){
        //     if(!obj.contains(i)){
        //         sum+=i;
        //         count++;
        //     }
        //     if(sum>maxSum){
        //         count--;
        //         break;
        //     }
        // }
        // return count;
    }
}