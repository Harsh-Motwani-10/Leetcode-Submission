class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> st = new Stack<>();
        int len = num.length();
        if(k==len) return "0";
        for(int i=0; i<len; i++){
            char n = num.charAt(i);
            while(!st.isEmpty() && st.peek()>n && k>0){ 
                st.pop();
                k--;
                }
                st.push(n);
     }
      while(k>0){
        st.pop();
        k--;
    }

     StringBuilder sb = new StringBuilder();
    for(char ch: st){
        sb.append(ch);
    } 
    int i = 0;
    while(i < sb.length() && sb.charAt(i) == '0') i++;
    
    String ans = sb.substring(i);
    return ans.isEmpty() ? "0" : ans;

    }
}