class Solution {
    public int[] arrayChange(int[] arr, int[][] replace) {
        HashMap<Integer,Integer> obj=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            obj.put(arr[i],i);
        }
        for(int[] i:replace){
            int old=i[0];
            int New=i[1];
            int idx=obj.get(old);
            arr[idx]=New;
            obj.remove(old);
            obj.put(New,idx);
        }
        return arr;

        // for(int[] j:replace){
        //     for(int i=0;i<arr.length;i++){
        //         if(j[0]==arr[i]){
        //             arr[i]=j[1];
        //             break;
        //         }
        //     }
        // }
        // return arr;
    }
}