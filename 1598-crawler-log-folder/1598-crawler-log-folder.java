class Solution {
    public int minOperations(String[] arr) {
        int depth=0;
        for(String i:arr){
            if(i.equals("../")){
                if(depth>0){
                    depth--;
                }
            }
            else if(i.equals("./")){
                continue;
            }
            else{
                depth++;
            }
        }
        return depth;

        // Stack<String> obj=new Stack<>();
        // for(String i:arr){
        //     if(i.equals("../")){
        //         if(!obj.isEmpty()){
        //             obj.pop();
        //         }
        //     }
        //     else if(!i.equals("./")){
        //         obj.add(i);
        //     }
        // }
        // return obj.size();
    }
}