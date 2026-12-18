class Solution {
    public int minimumSwaps(int[] nums) {
        int n = nums.length;
        int swap=0;
        int i=0; int j=n-1;
        while(i<j){
            while(i<j && nums[j]==0) j--;
            if(i<j && nums[i]==0){
                swap++;
                j--;
            }
            i++;
        }
        return swap;
    }
}