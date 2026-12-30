class Solution {
    public int[] minOperations(String str) {
        int n=str.length();
        int[] res=new int[n];
        int move=0;
        int count=0;
        for(int i=0;i<n;i++){
            res[i]=move;
            if(str.charAt(i)=='1'){
                count++;
            }
            move+=count;
        }
        move=0;
        count=0;
        for(int i=n-1;i>=0;i--){
            res[i]+=move;
            if(str.charAt(i)=='1'){
                count++;
            }
            move+=count;
        }
        return res;
    }
}