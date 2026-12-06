class Solution {
    public void wiggleSort(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
       for(int i=0; i<n; i++){
        ans[i] = nums[i];
       }
        Arrays.sort(ans);
        int small = (n-1)/2;
        int large = n-1;

      for(int i=0; i<n; i++){
        if(i%2==0) nums[i] = ans[small--];
        else nums[i] = ans[large--];
      }
    }
}