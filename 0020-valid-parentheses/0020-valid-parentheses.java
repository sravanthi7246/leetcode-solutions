class Solution {
    public boolean isValid(String s) {
        HashMap <Character,Character> mapped = new HashMap<Character,Character>();

        mapped.put(']','[');
        mapped.put(')','(');
        mapped.put('}','{');

        Stack<Character> stack = new Stack<Character>();

        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);

            if(!mapped.containsKey(c)){
                stack.push(c);
            }
            else{
                if(stack.isEmpty()){
                    return false;
                }
            
                char topelement = stack.pop();
                if(topelement != mapped.get(c)){
                  return false;
                }
            }
        }
        return stack.isEmpty();
    }
    
}