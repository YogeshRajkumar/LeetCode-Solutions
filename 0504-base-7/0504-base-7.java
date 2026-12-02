class Solution {
    public String convertToBase7(int n) {
        if(n==0){
            return "0";
        }
        boolean flag=false;
        if(n<0){
            n=-n;
            flag=true;
        }
        StringBuilder res=new StringBuilder();
        while(n>0){
            res.append(n%7);
            n/=7;
        }
        res.reverse();
        if(flag){
            res.insert(0,"-");
        }
        return res.toString();
    }
}