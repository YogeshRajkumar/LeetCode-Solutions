class Solution {
    public int titleToNumber(String str) {
        int res=0;
        int n=str.length();
        for(int i=0;i<n;i++){
            int num=str.charAt(i)-'A'+1;
            res=res+(num*(int)(Math.pow(26,n-1-i)));
        }
        return res;

        // int res=0;
        // for(char ch:str.toCharArray()){
        //     res=res*26+(ch-'A'+1);
        // }
        // return res;
    }
}