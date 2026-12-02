class Solution {
    public String toHex(int num) {
        if(num==0){
            return "0";
        }
        char[] arr={'0','1','2','3','4','5','6','7','8','9','a','b','c','d','e','f'};
        long n=num;
        if(num<0){
            n=num+4294967296L;
        }
        StringBuilder res=new StringBuilder();
        while(n>0){
            res.append(arr[(int)(n%16)]);
            n/=16;
        }
        res.reverse();
        return res.toString();
    }
}