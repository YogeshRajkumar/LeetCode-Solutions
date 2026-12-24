class Solution {
    public int secondHighest(String s) {
        int max=-1;
        int sec=-1;
        for(char i:s.toCharArray()){
            if(Character.isDigit(i)){
                int n=i-'0';
                if(max<n){
                    sec=max;
                    max=n;
                }
                else if(sec<n && n!=max){
                    sec=n;
                }
            }
        }
        return sec;
    }
}