class Solution {
    public int minSwaps(String s) {
        int max=0;
        int res=0;
        for(char i:s.toCharArray()){
            if(i=='['){
                res--;
            }
            else{
                res++;
            }
            max=Math.max(max,res);
        }
        return (max+1)/2;

        // Stack<Character> obj=new Stack<>();
        // for(char i:s.toCharArray()){
        //     if(i=='['){
        //         obj.add(i);
        //     }
        //     if(!obj.isEmpty() && i==']' && obj.peek()=='['){
        //         obj.pop();
        //     }
        // }
        // return (obj.size()+1)/2;
    }
}