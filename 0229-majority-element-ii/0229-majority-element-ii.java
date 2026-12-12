class Solution {
    public List<Integer> majorityElement(int[] arr) {
        HashMap<Integer,Integer> obj=new HashMap<>();
        for(int i:arr){
            obj.put(i,obj.getOrDefault(i,0)+1);
        }
        int n=arr.length/3;
        List<Integer> res=new ArrayList<>();
        for(Map.Entry<Integer,Integer> i:obj.entrySet()){
            if(i.getValue()>n){
                res.add(i.getKey());
            }
        }
        return res;
    }
}