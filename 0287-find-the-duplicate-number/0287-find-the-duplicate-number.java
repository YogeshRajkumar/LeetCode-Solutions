class Solution {
    public int findDuplicate(int[] arr) {
        int[] freq=new int[arr.length+1];
        for(int i:arr){
            freq[i]++;
        }
        for(int i:arr){
            if(freq[i]>1){
                return i;
            }
        }
        return -1;
        
        // HashSet<Integer> obj=new HashSet<>();
        // for(int i:arr){
        //     if(obj.contains(i)){
        //         return i;
        //     }
        //     obj.add(i);
        // }
        // return -1;
    }
}