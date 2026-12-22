class Solution {
    public boolean isValid(String s) {
         Stack<Character> stack = new Stack<>();
         Map<Character,Character> charMap = new HashMap<>();

         charMap.put(')','(');
         charMap.put('}','{');
         charMap.put(']','[');

         for(Character c: s.toCharArray()){
            if(!charMap.containsKey(c)){
                stack.push(c);
            }else if(!stack.isEmpty() && stack.peek()==charMap.get(c)){
                stack.pop();
            }else{
                return false;
            }
         }
         return stack.isEmpty();
    }
}
