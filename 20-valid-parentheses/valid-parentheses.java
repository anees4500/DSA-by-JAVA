class Solution {
    public boolean isValid(String s) {
         Stack<Character> stack = new Stack<>();

        for(char c : s.toCharArray()){

            if(c==')' || c == '}' || c==']'){
                if(stack.isEmpty()){
                    return false;
                }
                char ch = stack.pop();
                if(ch=='(' && c!=')'){
                    return false;
                }
                else if(ch=='{' && c!='}'){
                     return false;
                }
                else if(ch=='[' && c!=']'){
                    return false;
                }
            }
            else{
                stack.push(c);
            }

            
        }

        if(!stack.isEmpty()){
            return false;
        }

        return true;
    }
}