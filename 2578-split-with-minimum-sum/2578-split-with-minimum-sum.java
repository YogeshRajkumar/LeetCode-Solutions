class Solution {
    public int splitNum(int n) {
        char[] arr=String.valueOf(n).toCharArray();
        Arrays.sort(arr);
        int n1=0;
        int n2=0;
        for(int i=0;i<arr.length;i++){
            int x=arr[i]-'0';
            if(i%2==0){
                n1=n1*10+x;
            }
            else{
                n2=n2*10+x;
            }
        }
        return n1+n2;
    }
} 