class Solution {
    public List<List<Integer>> findDisappearedNumbers(int[] arr, int start, int end) {
        int n=end-start+1;
        boolean[] freq=new boolean[n];
        for(int i:arr){
            if(start<=i && i<=end){
                freq[i-start]=true;
            }
        }
        List<List<Integer>> res=new ArrayList<>();
        int i=0;
        while(i<n){
            if(freq[i]){
                i++;
                continue;
            }
            int s=i+start;
            while(i<n && !freq[i]){
                i++;
            }
            res.add(Arrays.asList(s,i-1+start));
        }
        return res;

        // Set<Integer> obj=new HashSet<>();
        // for(int i:arr){
        //     obj.add(i);
        // }
        // List<List<Integer>> res=new ArrayList<>();
        // int i=start;
        // while(i<=end){
        //     if(obj.contains(i)){
        //         i++;
        //         continue;
        //     }
        //     int s=i;
        //     while(i<=end && !obj.contains(i)){
        //         i++;
        //     }
        //     res.add(Arrays.asList(s,i-1));    
        // }
        // return res;
    }
}