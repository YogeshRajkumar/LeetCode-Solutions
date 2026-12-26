class Solution {
    public int findKthLargest(int[] arr, int k) {
        // PriorityQueue<Integer> obj=new PriorityQueue<>();
        // for(int i:arr){
        //     obj.add(i);
        //     if(k<obj.size()){
        //         obj.poll();
        //     }
        // }
        // return obj.peek();

        Arrays.sort(arr);
        return arr[arr.length-k];

        // Arrays.sort(arr);
        // int l=0;
        // int r=arr.length-1;
        // while(l<r){
        //     int temp=arr[l];
        //     arr[l++]=arr[r];
        //     arr[r--]=temp;
        // }
        // return arr[k-1];
    }
}