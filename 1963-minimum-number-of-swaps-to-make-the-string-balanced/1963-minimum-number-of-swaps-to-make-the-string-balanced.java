class Solution {
    public int minSwaps(String s) {
        Stack<Character> obj=new Stack<>();
        for(char i:s.toCharArray()){
            if(i=='['){
                obj.add(i);
            }
            if(!obj.isEmpty() && i==']' && obj.peek()=='['){
                obj.pop();
            }
        }
        return (obj.size()+1)/2;
    }
}