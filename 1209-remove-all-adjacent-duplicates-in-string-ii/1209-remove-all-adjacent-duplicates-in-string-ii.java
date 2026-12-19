class Solution {
    public String removeDuplicates(String str, int k) {
        Stack<int[]> s=new Stack<>();
        for(char ch:str.toCharArray()){
            if(!s.isEmpty() && ch==s.peek()[0]){
                s.peek()[1]++;
                if(s.peek()[1]==k){
                    s.pop();
                }
            }
            else{
                s.add(new int[]{ch,1});
            }
        }
        StringBuilder res=new StringBuilder();
        for(int[] i:s){
            for(int j=0;j<i[1];j++){
                res.append((char)(i[0]));
            }
        }
        return res.toString();
    }
}