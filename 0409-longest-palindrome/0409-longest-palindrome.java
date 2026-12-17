class Solution {
    public int longestPalindrome(String s) {
        int[] freq=new int[123];
        for(char i:s.toCharArray()){
            freq[i-'A']++;
        }
        int count=0;
        boolean flag=false;
        for(int i:freq){
            if(i%2==0){
                count+=i;
            }
            else{
                count+=i-1;
                flag=true;
            }
        }
        if(flag){
            count++;
        }
        return count;

        // Map<Character,Integer> obj=new HashMap<>();
        // for(char i:s.toCharArray()){
        //     obj.put(i,obj.getOrDefault(i,0)+1);
        // }
        // int count=0;
        // boolean flag=false;
        // for(Map.Entry<Character,Integer> i:obj.entrySet()){
        //     int n=i.getValue();
        //     if(n%2==0){
        //         count+=n;
        //     }
        //     else{
        //         count+=(n-1);
        //         flag=true;
        //     }
        // }
        // if(flag){
        //     count++;
        // }
        // return count;
    }
}