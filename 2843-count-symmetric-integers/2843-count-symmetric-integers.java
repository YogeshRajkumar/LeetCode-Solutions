class Solution {
    public int countSymmetricIntegers(int low, int high) {
        int count=0;
        for(int i=low;i<=high;i++){
            if(10<=i && i<=99){
                if(i/10==i%10){
                    count++;
                }
            }
            else if(1000<=i && i<=9999){
                if(Fn(i/100)==Fn(i%100)){
                    count++;
                }
            }
        }
        return count;
        
        // int count=0;
        // for(int i=low;i<=high;i++){
        //     String str=String.valueOf(i);
        //     int len=str.length();
        //     if(len%2!=0){
        //         continue;
        //     }
        //     int n=len/2;
        //     int l=0;
        //     int r=0;
        //     for(int x=0;x<n;x++){
        //         l+=str.charAt(x)-'0';
        //         r+=str.charAt(x+n)-'0';
        //     }
        //     if(l==r){
        //         count++;
        //     }
        // }
        // return count;
    }

    public int Fn(int n){
        return n%10 + n/10;
    }
}