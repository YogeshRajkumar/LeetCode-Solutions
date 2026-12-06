class Solution {
    public int getLucky(String s, int k) {
        int sum=0;
        for(char ch:s.toCharArray()){
            sum+=Fn(ch-'a'+1);
        }
        for(int i=1;i<k;i++){
            sum=Fn(sum);
        }
        return sum;
    }

    public int Fn(int n){
        int sum=0;
        while(n>0){
            sum+=n%10;
            n/=10;
        }
        return sum;
    }
}