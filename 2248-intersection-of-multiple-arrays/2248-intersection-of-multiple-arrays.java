class Solution {
    public List<Integer> intersection(int[][] arr) {
        int[] freq=new int[1001];
        for(int[] i:arr){
            for(int j:i){
                freq[j]++;
            }
        }
        List<Integer> res=new ArrayList<>();
        int n=arr.length;
        for(int i=1;i<1001;i++){
            if(freq[i]==n){
                res.add(i);
            }
        }
        return res;

        // int[] freq=new int[1001];
        // for(int[] i:arr){
        //     boolean[] temp=new boolean[1001];
        //     for(int j:i){
        //         if(!temp[j]){
        //             freq[j]++;
        //             temp[j]=true;
        //         }
        //     }
        // }
        // List<Integer> res=new ArrayList<>();
        // int n=arr.length;
        // for(int i=0;i<1001;i++){
        //     if(freq[i]==n){
        //         res.add(i);
        //     }
        // }
        // return res;
    }
}