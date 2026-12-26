class Solution {
    public int findKthLargest(int[] arr, int k) {
        Arrays.sort(arr);
        int l=0;
        int r=arr.length-1;
        while(l<r){
            int temp=arr[l];
            arr[l++]=arr[r];
            arr[r--]=temp;
        }
        return arr[k-1];
    }
}