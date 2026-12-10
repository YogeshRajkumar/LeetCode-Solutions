class Solution {
    public int[] singleNumber(int[] arr) {
        HashMap<Integer,Integer> obj=new HashMap<>();
        for(int i:arr){
            obj.put(i,obj.getOrDefault(i,0)+1);
        }
        ArrayList<Integer> res=new ArrayList<>();
        for(Map.Entry<Integer,Integer> i:obj.entrySet()){
            if(i.getValue()==1){
                res.add(i.getKey());
            }
        }
        int[] r=new int[res.size()];
        for(int i=0;i<res.size();i++){
            r[i]=res.get(i);
        }
        return r;
    }
}