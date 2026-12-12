class Solution {
    public int mostFrequentEven(int[] arr) {
        HashMap<Integer,Integer> obj=new HashMap<>();
        for(int i:arr){
            if(i%2==0){
                obj.put(i,obj.getOrDefault(i,0)+1);
            }
        }
        int count=0;
        int n=-1;
        for(Map.Entry<Integer,Integer> i:obj.entrySet()){
            if(i.getValue()>=count){
                if(i.getValue()==count){
                    n=Math.min(i.getKey(),n);
                }
                else{
                    n=i.getKey();
                }
                count=i.getValue();
            }
        }
        return n;
    }
}