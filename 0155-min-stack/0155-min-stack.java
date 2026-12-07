class MinStack {
    Stack<Integer> obj;
    Stack<Integer> min;

    public MinStack() {
        obj=new Stack<>();
        min=new Stack<>();
    }
    
    public void push(int n) {
        obj.add(n);
        if(min.isEmpty()){
            min.add(n);
        }
        else{
            min.add(Math.min(n,min.peek()));
        }
    }
    
    public void pop() {
        obj.pop();
        min.pop();
    }
    
    public int top() {
        return obj.peek();
    }
    
    public int getMin() {
        return min.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */