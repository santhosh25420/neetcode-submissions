class Solution {
    public int evalRPN(String[] tokens) {
        
        Stack<Integer> number = new Stack<>();

        for(String s: tokens){
            if((s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/"))){
                int op1 = number.pop();
                int op2 = number.pop();
                if(s.equals("+")){
                    number.push(op2+op1);
                }
                if(s.equals("*")){
                    number.push(op2*op1);
                }if(s.equals("-")){
                    number.push(op2-op1);
                }if(s.equals("/")){
                    number.push(op2/op1);
                }
            }else{
                number.push(Integer.parseInt(s));
            }
        }
        return number.pop();
        
    }
}
