class Solution {
    public int minimumSum(int num) {
        char[] arr=String.valueOf(num).toCharArray();
        Arrays.sort(arr);
        int sum=0;
        sum+=(arr[0]-'0')*10+(arr[3]-'0');
        sum+=(arr[1]-'0')*10+(arr[2]-'0');
        return sum; 
    }
}