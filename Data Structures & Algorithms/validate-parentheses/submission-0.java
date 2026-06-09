class Solution {
    public boolean isValid(String s) {
        Stack<Character> brackets = new Stack<Character>();
        for(char c: s.toCharArray()){
            if (c == '[' ||c == '(' ||c == '{' ){
                brackets.push(c);
            }
            else {
                if(brackets.size()==0) return false;
            
                else{
                char top = brackets.peek();
                if((c == ']' && top == '[' ) ||
                (c==')' && top =='(')|| 
                (c=='}'&& top== '{'))  brackets.pop();

                else return false;
            }
        }
    }
    return brackets.isEmpty();
}
}
