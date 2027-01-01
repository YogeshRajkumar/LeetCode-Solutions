class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer> obj=new HashMap<>();
        for(char i:s.toCharArray()){
            obj.put(i,obj.getOrDefault(i,0)+1);
        }
        List<Map.Entry<Character,Integer>> l=new ArrayList<>(obj.entrySet());  
        StringBuilder res=new StringBuilder();
        l.sort((a,b) -> b.getValue() - a.getValue());
        for(Map.Entry<Character,Integer> i:l){
            for(int x=0;x<i.getValue();x++){
                res.append(i.getKey());
            }
        }
        return res.toString();
    }
}