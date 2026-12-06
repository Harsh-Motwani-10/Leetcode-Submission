class Solution {
    public int findLengthOfShortestSubarray(int[] arr) {
        int n = arr.length;
        int i=0; int j=n-1;
        while(i<arr.length-1 && arr[i] <= arr[i+1]) i++;
        if(i == n-1) return 0;
        while(j>0 && arr[j]>=arr[j-1]) j--;
        
        int ans = Math.min(n-i-1,j);

        int left =0; int right = j;
        while (left <= i && right < n) {
            if (arr[left] <= arr[right]) {
                // Elements can be connected
                ans = Math.min(ans, right - left - 1);
                left++;
            } 
            else {
                // Find a larger element in suffix
                right++;
            }
        }
        return ans;
    }
}