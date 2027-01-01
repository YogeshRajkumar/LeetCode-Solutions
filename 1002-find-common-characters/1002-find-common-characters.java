class Solution {
    public List<String> commonChars(String[] arr) {
        List<String> res=new ArrayList<>();
        for(int i=0;i<arr[0].length();i++){
            char ch=arr[0].charAt(i);
            boolean found=true;
            for(int j=1;j<arr.length;j++){
                int idx=arr[j].indexOf(ch);
                if(idx==-1){
                    found=false;
                    break;
                }
                arr[j]=arr[j].substring(0,idx)+arr[j].substring(idx+1);
            }
            if(found){
                res.add(String.valueOf(ch));
            }
        }
        return res;
    }
}   