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

// class Solution {
//     public int minimumBuckets(String hamsters) {
//         char[]arr = hamsters.toCharArray();
//         int n=arr.length;
//         int cnt=0;
//         for(int i=0;i<n;i++){
//             if(arr[i] == 'H'){
//                 if(i>0 && arr[i-1] == 'B')continue;

//                 if(i<n-1 && arr[i+1] == '.'){
//                     arr[i+1] = 'B';
//                     cnt++;
//                 }else if(i>0 && arr[i-1] == '.'){
//                     arr[i-1]='B';
//                     cnt++;
//                 }else return -1;
//             }
//         }
//         return cnt;
//     }
// }
