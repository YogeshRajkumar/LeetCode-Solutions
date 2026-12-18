class Solution {
    public int[] topKFrequent(int[] arr, int k) {
        HashMap<Integer,Integer> obj=new HashMap<>();
        for(int i:arr){
            obj.put(i,obj.getOrDefault(i,0)+1);
        }
        PriorityQueue<Integer> q=new PriorityQueue<>((a,b) -> obj.get(b)-obj.get(a));
        for(int i:obj.keySet()){
            q.add(i);
        }
        int[] res=new int[k];
        int x=0;
        while(x<k){
            res[x++]=q.poll();
        }
        return res;

        // HashMap<Integer,Integer> obj=new HashMap<>();
        // for(int i:arr){
        //     obj.put(i,obj.getOrDefault(i,0)+1);
        // }
        // List<Map.Entry<Integer,Integer>> list=new ArrayList<>(obj.entrySet());
        // list.sort((a,b) -> b.getValue() - a.getValue());
        // int[] res=new int[k];
        // int x=0;
        // for(Map.Entry<Integer,Integer> i:list){
        //     if(x<k){
        //         res[x++]=i.getKey();
        //     }
        //     else{
        //         break;
        //     }
        // }
        // return res;
    }
}