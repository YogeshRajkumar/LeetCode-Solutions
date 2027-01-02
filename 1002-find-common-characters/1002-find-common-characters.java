class Solution {
    public List<String> commonChars(String[] arr) {
        int[] freq=new int[26];
        for(char i:arr[0].toCharArray()){
            freq[i-'a']++;
        }
        for(int i=1;i<arr.length;i++){
            int[] temp=new int[26];
            for(char x:arr[i].toCharArray()){
                temp[x-'a']++;
            }
            for(int j=0;j<26;j++){
                freq[j]=Math.min(temp[j],freq[j]);
            }
        }
        List<String> res=new ArrayList<>();
        for(int i=0;i<26;i++){
            while(freq[i]>0){
                res.add(String.valueOf((char)(i+'a')));
                freq[i]--;
            }
        }
        return res;

        // List<String> res=new ArrayList<>();
        // for(int i=0;i<arr[0].length();i++){
        //     char ch=arr[0].charAt(i);
        //     boolean found=true;
        //     for(int j=1;j<arr.length;j++){
        //         int idx=arr[j].indexOf(ch);
        //         if(idx==-1){
        //             found=false;
        //             break;
        //         }
        //         arr[j]=arr[j].substring(0,idx)+arr[j].substring(idx+1);
        //     }
        //     if(found){
        //         res.add(String.valueOf(ch));
        //     }
        // }
        // return res;
    }
}   