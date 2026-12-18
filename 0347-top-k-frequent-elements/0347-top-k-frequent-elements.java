class Solution {
    public int[] topKFrequent(int[] arr, int k) {
        HashMap<Integer,Integer> obj=new HashMap<>();
        for(int i:arr){
            obj.put(i,obj.getOrDefault(i,0)+1);
        }
        List<Map.Entry<Integer,Integer>> list=new ArrayList<>(obj.entrySet());
        list.sort((a,b) -> b.getValue() - a.getValue());
        int[] res=new int[k];
        int x=0;
        for(Map.Entry<Integer,Integer> i:list){
            if(x<k){
                res[x++]=i.getKey();
            }
            else{
                break;
            }
        }
        return res;
    }
}