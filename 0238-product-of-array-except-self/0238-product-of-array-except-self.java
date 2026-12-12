class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n =nums.length;
        int product = 1;
        int withoutZero =1; 
        boolean firstZero = true;
        for(int i=0; i<n; i++){
            product *=nums[i];
            if(nums[i]==0 && firstZero){ 
                firstZero = false;
                continue;
                }
            withoutZero *= nums[i];
        }

        for(int i=0; i<n; i++){
            if(nums[i]!= 0) nums[i] = product/nums[i];
            else nums[i] = withoutZero;
        }
        return nums;
    }
}