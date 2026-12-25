class Solution {
    public void duplicateZeros(int[] arr) {
        int cnt = 0;
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            if (arr[i] == 0)
                cnt++;
        }
        int i = n-1;
        int j = n-1+cnt;
        while(i<j){
            if(j<n) arr[j]=arr[i];
            if(arr[i]==0){
                j--;
                if(j<n) arr[j]=0;
            }
            i--;
            j--;
        }
    }
}