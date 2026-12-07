class Solution {
    public int minimumBuckets(String hamsters) {
        int food =0;
        int n = hamsters.length();
        StringBuilder sb = new StringBuilder(hamsters);
        for(int i=0; i<n; i++){
        if(sb.charAt(i)!='H') continue;
        
        boolean leftFed = i > 0 && sb.charAt(i-1) == 'F';
        boolean rightFed = i < n-1 && sb.charAt(i+1) == 'F';
        if(leftFed || rightFed) continue;

        if(i<n-1 && sb.charAt(i+1)=='.'){
            sb.setCharAt(i+1,'F');
            food++;
        }
        else if(i>0 && sb.charAt(i-1)=='.'){
            sb.setCharAt(i-1,'F');
            food++;
        }
           else return -1;
        }
        return food;
    }
}