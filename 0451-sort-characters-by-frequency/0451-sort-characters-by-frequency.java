class Solution {
    public String frequencySort(String s) {
        int[] freq=new int[123];
        int max=0;
        for(char i:s.toCharArray()){
            freq[i]++;
            max=Math.max(freq[i],max);
        }
        StringBuilder res=new StringBuilder();
        for(int i=max;i>=1;i--){
            for(int j=48;j<123;j++){
                if(freq[j]==i){
                    for(int x=0;x<freq[j];x++){
                        res.append((char)(j));
                    }
                }
            }
        }
        return res.toString();

        // HashMap<Character,Integer> obj=new HashMap<>();
        // for(char i:s.toCharArray()){
        //     obj.put(i,obj.getOrDefault(i,0)+1);
        // }
        // List<Map.Entry<Character,Integer>> list=new ArrayList<>(obj.entrySet());
        // list.sort((a,b) -> b.getValue() - a.getValue());
        // StringBuilder res=new StringBuilder(); 
        // for(Map.Entry<Character,Integer> i:list){
        //     for(int x=0;x<i.getValue();x++){
        //         res.append(i.getKey());
        //     }
        // }
        // return res.toString();
    }
}