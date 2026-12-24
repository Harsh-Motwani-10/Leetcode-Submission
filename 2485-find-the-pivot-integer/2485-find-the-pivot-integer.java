class Solution {
    public int pivotInteger(int n) {
        // 1 + 2 + ... + x = x + ... + n
        // (1 + x) * x / 2 = (x + n) * (n - x + 1) / 2
        //         x + x^2 = nx - x^2 + x + n^2 - nx + n
        //         2 * x^2 = n^2 + n
        //               x = sqrt((n^2 + n) / 2)

        int totalSum = n*(n+1) / 2;
        int x = (int)Math.sqrt(totalSum);

        return (x*x == totalSum) ? x : -1;
    }
}

/*class Solution {
    public int pivotInteger(int n) {
        int totalSum = n*(n+1)/2;
        int[] prefSum = new int[n+1];
        prefSum[0]=0;
        for(int i=1; i<=n; i++){
            prefSum[i] = prefSum[i-1]+i;
            int rightSum = totalSum-prefSum[i-1];
            if(rightSum == prefSum[i]) return i;
        }
        return -1;
    }
}
*/ 