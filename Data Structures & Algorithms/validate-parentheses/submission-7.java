class Solution {
    public boolean isValid(String s) {
         Stack<Character> stack = new Stack<>();
        Map<Character, Character> characterCharacterMap = new HashMap<>();
        characterCharacterMap.put('{','}');
        characterCharacterMap.put('[',']');
        characterCharacterMap.put('(',')');
        for(char c: s.toCharArray()){
            if(characterCharacterMap.containsKey(c)){
                stack.push(c);
            } else if(!stack.isEmpty() && characterCharacterMap.get(stack.pop()) == c){
                continue;
            } else {
                return false;
            }
        }
        return stack.isEmpty();
    }
}
