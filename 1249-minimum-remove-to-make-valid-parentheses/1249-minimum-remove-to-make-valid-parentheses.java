class Solution {
    public String minRemoveToMakeValid(String s) {
        Stack<Integer> st = new Stack<>();

        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)=='(') st.push(i);
            else if (s.charAt(i)==')'){ 
                if(!st.isEmpty() && s.charAt(st.peek()) == '(') st.pop();
                else st.push(i);
                }
        }
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<s.length(); i++){
            if(!st.contains(i)) sb.append(s.charAt(i));  //tc. n square
        }
        return sb.toString();
    }
}
// TC. N
// class Solution {
//     public String minRemoveToMakeValid(String s) {

//         StringBuilder sb = new StringBuilder();
//         int open = 0;

//         // Pass 1: Remove invalid closing parentheses
//         for (int i = 0; i < s.length(); i++) {

//             char ch = s.charAt(i);

//             if (ch == '(') {
//                 open++;
//             }
//             else if (ch == ')') {

//                 if (open == 0) {
//                     continue;
//                 }

//                 open--;
//             }

//             sb.append(ch);
//         }

//         // Pass 2: Remove extra opening parentheses
//         StringBuilder ans = new StringBuilder();

//         for (int i = sb.length() - 1; i >= 0; i--) {

//             char ch = sb.charAt(i);

//             if (ch == '(' && open > 0) {
//                 open--;
//                 continue;
//             }

//             ans.append(ch);
//         }

//         return ans.reverse().toString();
//     }
// }
