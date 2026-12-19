class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        String[] prefixStr = new String[n+1];
        prefixStr[0] = "";
        for(int i=1; i<=n; i++){
            prefixStr[i] = prefixStr[i-1]+words[i-1]; 
        }
        for(int i=0; i<=n; i++){
            String str = prefixStr[i];
            if(str.equals(s)) return true;
        }
        return false;
    }
}