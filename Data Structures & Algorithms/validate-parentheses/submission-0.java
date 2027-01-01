class Solution {
    public boolean isValid(String s) {
        Stack<Character> brackets = new Stack<>();
        Map<Character, Character> complementBrackets = new HashMap<>();
        char[] chrArr = s.toCharArray();

        complementBrackets.put(')','(');
        complementBrackets.put(']','[');
        complementBrackets.put('}','{');

        for(char c : chrArr){
            if(complementBrackets.containsKey(c)){
                if(!brackets.isEmpty() && brackets.peek() == complementBrackets.get(c)){
                    brackets.pop();
                }
                else{
                    return false;
                }
                }
            else{
                brackets.push(c);
            }
            
        }
        return brackets.isEmpty();
    }
}
