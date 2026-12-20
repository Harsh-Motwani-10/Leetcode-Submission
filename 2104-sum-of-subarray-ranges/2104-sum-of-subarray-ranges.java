class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;
        int n = nums.length;
        for(int i=0; i<n; i++){
            int maxVal = Integer.MIN_VALUE;
            int minVal = Integer.MAX_VALUE;
            for(int j=i; j<n; j++){
                maxVal = Math.max(maxVal,nums[j]);
                minVal = Math.min(minVal,nums[j]);
                sum += maxVal-minVal;
            }
        }
        return sum;
    }
}