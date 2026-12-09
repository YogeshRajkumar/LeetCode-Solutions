class BrowserHistory {
    ArrayList<String> obj=new ArrayList<>();
    int current=0;
    public BrowserHistory(String home) {
        obj.add(home);
        current=0;
    }
    
    public void visit(String url) {
        while(obj.size()>current+1){
            obj.remove(obj.size()-1);
        }
        obj.add(url);
        current++;
    }
    
    public String back(int steps) {
        current=Math.max(0,current-steps);
        return obj.get(current);
    }
    
    public String forward(int steps) {
        current=Math.min(obj.size()-1,current+steps);
        return obj.get(current);
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */