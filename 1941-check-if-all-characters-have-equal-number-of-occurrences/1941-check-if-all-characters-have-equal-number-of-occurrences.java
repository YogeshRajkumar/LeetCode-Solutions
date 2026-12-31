class Solution {
    public boolean areOccurrencesEqual(String s) {
        int[] freq=new int[26];
        for(char i:s.toCharArray()){
            freq[i-'a']++;
        }
        int x=0;
        for(int i=0;i<26;i++){
            if(freq[i]!=0){
                if(x==0){
                    x=freq[i];
                }
                else if(x!=freq[i]){
                    return false;
                }
            }
        }
        return true;

        // HashMap<Character,Integer> obj=new HashMap<>();
        // for(char ch:s.toCharArray()){
        //     obj.put(ch,obj.getOrDefault(ch,0)+1);
        // }
        // int x=0;
        // for(int i:obj.values()){
        //     if(x==0){
        //         x=i;
        //     }
        //     else if(i!=x){
        //         return false;
        //     }
        // }
        // return true;
    }
}