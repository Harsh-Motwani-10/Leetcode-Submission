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

// class Solution {
//     public int evalRPN(String[] tokens) {
//          Stack<Integer> stack = new Stack<>();

//         for (String token : tokens) {
//             switch (token) {
//                 case "+":
//                     stack.push(stack.pop() + stack.pop());
//                     break;

//                 case "-": {
//                     int b = stack.pop();
//                     int a = stack.pop();
//                     stack.push(a - b);
//                     break;
//                 }

//                 case "*":
//                     stack.push(stack.pop() * stack.pop());
//                     break;

//                 case "/": {
//                     int b = stack.pop();
//                     int a = stack.pop();
//                     stack.push(a / b);  // integer division
//                     break;
//                 }

//                 default:
//                     stack.push(Integer.parseInt(token));
//             }
//         }
//         return stack.pop();
//     }
// }
