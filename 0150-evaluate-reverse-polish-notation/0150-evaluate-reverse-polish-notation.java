class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        for(int i=0; i<tokens.length; i++){
        if(tokens[i].equals("+") || tokens[i].equals("-") ||
               tokens[i].equals("*") || tokens[i].equals("/")){
            int sec = st.pop();  // RPN - second popped element is the first operand.
            int first = st.pop();
            char op = tokens[i].charAt(0);
            int ans = res(first, sec, op);
            st.push(ans);
            }
            else st.push(Integer.parseInt(tokens[i]));
        }
        return st.pop();
    }

    int res(int a, int b, char op){
        if(op == '+') return a+b;
        else if(op == '-') return a-b;
        else if(op == '*') return a*b;
        else return a/b;
    }
}