class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        long firstTwo = Math.abs((long) nums[0]*nums[1]);
        long lastTwo = Math.abs((long) nums[n-2]*nums[n-1]);
        long firstLast = Math.abs((long) nums[0]*nums[n-1]);

        long max = Math.max(firstTwo, Math.max(lastTwo, firstLast));

        return max*100000;
    }
}