class Solution {
    public boolean areOccurrencesEqual(String s) {
        HashMap<Character,Integer> obj=new HashMap<>();
        int n=0;
        for(char ch:s.toCharArray()){
            obj.put(ch,obj.getOrDefault(ch,0)+1);
            n=obj.get(ch);
        }
        for(Map.Entry<Character,Integer> i:obj.entrySet()){
            if(i.getValue()!=n){
                return false;
            }
        }
        return true;
    }
}