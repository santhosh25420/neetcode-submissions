class MinStack {

    Stack<Integer> realStack = new Stack<>();
    Stack<Integer> minStack = new Stack<>();
    public MinStack() {
        
    }
    
    

    public void push(int val){
        realStack.push(val);
        minStack.push(getMin());
    }

    public void pop(){
        realStack.pop();
        minStack.pop();
    }

    public int top(){
        return this.realStack.peek();

    }

    public int getMin(){
        if(this.minStack.isEmpty()){
            return this.realStack.peek();
        }else{
            return (this.realStack.peek()>=this.minStack.peek())?this.minStack.peek(): this.realStack.peek();
        }
    }
}
